class Ruta {
    constructor(json) {
        this.id = json ? (json.id || 0) : 0;
        this.nombre = json ? (json.nombre || "") : "";
        this.descripcion = json ? (json.descripcion || "") : "";
        this.idCiudad = json && json.ciudad ? json.ciudad.id : 0;
        this.idTipo = json && json.tipo ? json.tipo.id : 0;
        this.ciudad = json ? json.ciudad : null;
        this.tipo = json ? json.tipo : null;
    }
    toDTO() {
        return { id: this.id, nombre: this.nombre, descripcion: this.descripcion, idCiudad: this.idCiudad, idTipo: this.idTipo };
    }
}
