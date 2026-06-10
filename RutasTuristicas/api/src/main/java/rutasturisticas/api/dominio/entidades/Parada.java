package rutasturisticas.api.dominio.entidades;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "parada")
public class Parada {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "parada_id_seq")
    @SequenceGenerator(name = "parada_id_seq", sequenceName = "parada_id_seq", allocationSize = 1)
    @Column(name = "id")
    private int id;

    @Column(name = "orden", nullable = false)
    private int orden;

    @Column(name = "nombre", length = 50, nullable = false)
    private String nombre;

    @ManyToOne
    @JoinColumn(name = "idruta", referencedColumnName = "id", nullable = false)
    @JsonIgnore
    private Ruta ruta;

    @Column(name = "longitud", nullable = false)
    private double longitud;

    @Column(name = "latitud", nullable = false)
    private double latitud;

    @Column(name = "tiempo")
    private Integer tiempo;

    @Column(name = "descripcion")
    private String descripcion;

    public Parada() {}

    public Parada(int id, int orden, String nombre, Ruta ruta,
                  double longitud, double latitud, Integer tiempo, String descripcion) {
        this.id = id;
        this.orden = orden;
        this.nombre = nombre;
        this.ruta = ruta;
        this.longitud = longitud;
        this.latitud = latitud;
        this.tiempo = tiempo;
        this.descripcion = descripcion;
    }

    // idRuta es calculado y expuesto en el JSON para que el frontend lo use
    public int getIdRuta() {
        return ruta != null ? ruta.getId() : 0;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getOrden() { return orden; }
    public void setOrden(int orden) { this.orden = orden; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Ruta getRuta() { return ruta; }
    public void setRuta(Ruta ruta) { this.ruta = ruta; }

    public double getLongitud() { return longitud; }
    public void setLongitud(double longitud) { this.longitud = longitud; }

    public double getLatitud() { return latitud; }
    public void setLatitud(double latitud) { this.latitud = latitud; }

    public Integer getTiempo() { return tiempo; }
    public void setTiempo(Integer tiempo) { this.tiempo = tiempo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}
