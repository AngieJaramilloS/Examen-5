class Parada {
    constructor(json) {
        this.id = json ? (json.id || 0) : 0;
        this.orden = json ? (json.orden || 1) : 1;
        this.nombre = json ? (json.nombre || "") : "";
        this.idRuta = json ? (json.idRuta || 0) : 0;
        this.latitud = json ? (json.latitud || 0) : 0;
        this.longitud = json ? (json.longitud || 0) : 0;
        this.tiempo = json ? (json.tiempo || null) : null;
        this.descripcion = json ? (json.descripcion || "") : "";
    }
    toDTO() {
        return { id: this.id, orden: this.orden, nombre: this.nombre, idRuta: this.idRuta,
                 latitud: this.latitud, longitud: this.longitud, tiempo: this.tiempo, descripcion: this.descripcion };
    }
}
