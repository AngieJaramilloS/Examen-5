app.service("ParadaServicio", function ($http) {
    const URL = "http://localhost:8080/api/paradas/";

    this.listar = () => $http.get(URL).then(r => r.data);
    this.obtener = (id) => $http.get(`${URL}${id}`).then(r => r.data);
    this.listarPorRuta = (idRuta) => $http.get(`${URL}ruta/${idRuta}`).then(r => r.data);
    this.agregar = (dto) => $http.post(URL, dto).then(r => r.data);
    this.modificar = (dto) => $http.put(URL, dto).then(r => r.data);
    this.eliminar = (id) => $http.delete(`${URL}${id}`).then(r => r.data);
});
