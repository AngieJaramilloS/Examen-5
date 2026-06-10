app.service("RutaServicio", function ($http) {
    const URL = "http://localhost:8080/api/rutas/";

    this.listar = () => $http.get(URL).then(r => r.data);
    this.obtener = (id) => $http.get(`${URL}${id}`).then(r => r.data);
    this.listarPorCiudad = (idCiudad) => $http.get(`${URL}ciudad/${idCiudad}`).then(r => r.data);
    this.agregar = (dto) => $http.post(URL, dto).then(r => r.data);
    this.modificar = (dto) => $http.put(URL, dto).then(r => r.data);
    this.eliminar = (id) => $http.delete(`${URL}${id}`).then(r => r.data);
});
