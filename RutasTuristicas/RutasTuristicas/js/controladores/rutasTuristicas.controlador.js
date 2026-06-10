app.controller("RutasTuristicasControlador", function ($scope, CiudadServicio, RutaServicio, ParadaServicio, $http) {

    // ─── Estado ───────────────────────────────────────────────────────────────
    $scope.ciudades = [];
    $scope.ciudadSeleccionada = null;

    $scope.rutas = [];
    $scope.rutaSeleccionada = null;
    $scope.frmRuta = {};
    $scope.mostrarFrmRuta = false;
    $scope.tipos = [];

    $scope.paradas = [];
    $scope.frmParada = {};
    $scope.mostrarFrmParada = false;

    $scope.mapa = null;
    $scope.marcadores = [];

    // ─── Inicialización ───────────────────────────────────────────────────────
    $scope.inicializar = () => {
        CiudadServicio.listar().then(data => {
            $scope.ciudades = data
                .map(d => new Ciudad(d))
                .sort((a, b) => a.nombre.localeCompare(b.nombre));
        });
        $http.get("http://localhost:8080/api/tipos/").then(r => {
            $scope.tipos = r.data;
        });
    };

    // ─── Ciudades ─────────────────────────────────────────────────────────────
    $scope.seleccionarCiudad = (ciudad) => {
        $scope.ciudadSeleccionada = ciudad;
        $scope.rutaSeleccionada = null;
        $scope.paradas = [];
        $scope.frmRuta = {};
        $scope.mostrarFrmRuta = false;
        $scope.mostrarFrmParada = false;
        $scope.limpiarMapa();
        RutaServicio.listarPorCiudad(ciudad.id).then(data => {
            $scope.rutas = data.map(d => new Ruta(d));
        });
    };

    // ─── Rutas ────────────────────────────────────────────────────────────────
    $scope.seleccionarRuta = (ruta) => {
        $scope.rutaSeleccionada = ruta;
        $scope.frmParada = {};
        $scope.mostrarFrmParada = false;
        $scope.cargarParadas(ruta.id);
    };

    $scope.mostrarFormRuta = () => {
        $scope.frmRuta = { id: 0, nombre: "", descripcion: "", idCiudad: $scope.ciudadSeleccionada.id, idTipo: 0 };
        $scope.mostrarFrmRuta = true;
    };

    $scope.editarRuta = (ruta) => {
        $scope.frmRuta = { id: ruta.id, nombre: ruta.nombre, descripcion: ruta.descripcion,
                           idCiudad: ruta.idCiudad, idTipo: ruta.idTipo };
        $scope.mostrarFrmRuta = true;
    };

    $scope.cancelarRuta = () => {
        $scope.frmRuta = {};
        $scope.mostrarFrmRuta = false;
    };

    $scope.guardarRuta = () => {
        const dto = angular.copy($scope.frmRuta);
        const accion = dto.id ? RutaServicio.modificar(dto) : RutaServicio.agregar(dto);
        accion.then(() => {
            $scope.mostrarFrmRuta = false;
            $scope.frmRuta = {};
            RutaServicio.listarPorCiudad($scope.ciudadSeleccionada.id).then(data => {
                $scope.rutas = data.map(d => new Ruta(d));
            });
        });
    };

    $scope.eliminarRuta = (id) => {
        if (confirm("¿Está seguro de eliminar esta ruta? Se eliminarán todas sus paradas.")) {
            RutaServicio.eliminar(id).then(() => {
                if ($scope.rutaSeleccionada && $scope.rutaSeleccionada.id === id) {
                    $scope.rutaSeleccionada = null;
                    $scope.paradas = [];
                    $scope.limpiarMapa();
                }
                RutaServicio.listarPorCiudad($scope.ciudadSeleccionada.id).then(data => {
                    $scope.rutas = data.map(d => new Ruta(d));
                });
            });
        }
    };

    // ─── Paradas ──────────────────────────────────────────────────────────────
    $scope.cargarParadas = (idRuta) => {
        ParadaServicio.listarPorRuta(idRuta).then(data => {
            $scope.paradas = data.map(d => new Parada(d));
            $scope.renderizarMapa($scope.paradas);
        });
    };

    $scope.mostrarFormParada = () => {
        $scope.frmParada = { id: 0, orden: $scope.paradas.length + 1, nombre: "",
                             idRuta: $scope.rutaSeleccionada.id, latitud: 0, longitud: 0, tiempo: null, descripcion: "" };
        $scope.mostrarFrmParada = true;
    };

    $scope.editarParada = (parada) => {
        $scope.frmParada = angular.copy(parada);
        $scope.mostrarFrmParada = true;
    };

    $scope.cancelarParada = () => {
        $scope.frmParada = {};
        $scope.mostrarFrmParada = false;
    };

    $scope.guardarParada = () => {
        const dto = angular.copy($scope.frmParada);
        const accion = dto.id ? ParadaServicio.modificar(dto) : ParadaServicio.agregar(dto);
        accion.then(() => {
            $scope.mostrarFrmParada = false;
            $scope.frmParada = {};
            $scope.cargarParadas($scope.rutaSeleccionada.id);
        });
    };

    $scope.eliminarParada = (id) => {
        if (confirm("¿Está seguro de eliminar esta parada?")) {
            ParadaServicio.eliminar(id).then(() => {
                $scope.cargarParadas($scope.rutaSeleccionada.id);
            });
        }
    };

    // ─── Mapa Leaflet ─────────────────────────────────────────────────────────
    $scope.limpiarMapa = () => {
        if ($scope.mapa) {
            $scope.mapa.remove();
            $scope.mapa = null;
        }
        $scope.marcadores = [];
    };

    $scope.renderizarMapa = (paradas) => {
        // Destruir mapa anterior si existe
        if ($scope.mapa) {
            $scope.mapa.remove();
            $scope.mapa = null;
        }

        if (!paradas || paradas.length === 0) return;

        setTimeout(() => {
            const mapaDiv = document.getElementById("mapaRuta");
            if (!mapaDiv) return;

            const mapa = L.map("mapaRuta");
            $scope.mapa = mapa;

            L.tileLayer("https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png", {
                attribution: "© OpenStreetMap contributors"
            }).addTo(mapa);

            const puntos = [];
            paradas.forEach((p, i) => {
                const lat = parseFloat(p.latitud);
                const lon = parseFloat(p.longitud);
                if (isNaN(lat) || isNaN(lon)) return;

                const marker = L.marker([lat, lon]).addTo(mapa);
                marker.bindPopup(`<b>${i + 1}. ${p.nombre}</b><br>${p.descripcion || ""}`);
                puntos.push([lat, lon]);
            });

            if (puntos.length > 0) {
                mapa.fitBounds(puntos, { padding: [30, 30] });
                if (puntos.length > 1) {
                    L.polyline(puntos, { color: "#0d6efd", weight: 3, dashArray: "6,4" }).addTo(mapa);
                }
            }
        }, 200);
    };

    // ─── Inicio ───────────────────────────────────────────────────────────────
    $scope.inicializar();
});
