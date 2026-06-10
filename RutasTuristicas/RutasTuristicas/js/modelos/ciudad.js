class Ciudad {
    constructor(json) {
        this.id = json ? (json.id || 0) : 0;
        this.nombre = json ? (json.nombre || "") : "";
        this.longitud = json ? (json.longitud || 0) : 0;
        this.latitud = json ? (json.latitud || 0) : 0;
        this.pais = json && json.pais ? { id: json.pais.id, nombre: json.pais.nombre, codigoAlfa2: json.pais.codigoAlfa2 } : {};
    }
}
