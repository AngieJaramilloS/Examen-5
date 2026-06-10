package rutasturisticas.api.presentacion.controladores;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import rutasturisticas.api.aplicacion.servicios.RutaServicio;
import rutasturisticas.api.dominio.dtos.RutaDTO;
import rutasturisticas.api.dominio.entidades.Ruta;

@RestController
@RequestMapping("/api/rutas")
@CrossOrigin(origins = "*")
public class RutaControlador {

    @Autowired
    private RutaServicio servicio;

    @GetMapping("/")
    public List<Ruta> listar() {
        return servicio.listar();
    }

    @GetMapping("/{id}")
    public Ruta obtener(@PathVariable int id) {
        return servicio.get(id);
    }

    @GetMapping("/ciudad/{idCiudad}")
    public List<Ruta> listarPorCiudad(@PathVariable int idCiudad) {
        return servicio.listarPorCiudad(idCiudad);
    }

    @PostMapping("/")
    public Ruta agregar(@RequestBody RutaDTO dto) {
        return servicio.agregar(dto);
    }

    @PutMapping("/")
    public Ruta modificar(@RequestBody RutaDTO dto) {
        return servicio.modificar(dto);
    }

    @DeleteMapping("/{id}")
    public boolean eliminar(@PathVariable int id) {
        return servicio.eliminar(id);
    }
}
