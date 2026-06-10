app.service("CiudadServicio", function ($http) {
    const URL = "http://localhost:8080/api/ciudades/";

    this.listar = () => $http.get(URL).then(r => r.data);
    this.obtener = (id) => $http.get(`${URL}${id}`).then(r => r.data);
    this.agregar = (ciudad) => $http.post(URL, ciudad).then(r => r.data);
    this.modificar = (ciudad) => $http.put(URL, ciudad).then(r => r.data);
    this.eliminar = (id) => $http.delete(`${URL}${id}`).then(r => r.data);
});
