package rutasturisticas.api.presentacion.controladores;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import rutasturisticas.api.aplicacion.servicios.ParadaServicio;
import rutasturisticas.api.dominio.dtos.ParadaDTO;
import rutasturisticas.api.dominio.entidades.Parada;

@RestController
@RequestMapping("/api/paradas")
@CrossOrigin(origins = "*")
public class ParadaControlador {

    @Autowired
    private ParadaServicio servicio;

    @GetMapping("/")
    public List<Parada> listar() {
        return servicio.listar();
    }

    @GetMapping("/{id}")
    public Parada obtener(@PathVariable int id) {
        return servicio.get(id);
    }

    @GetMapping("/ruta/{idRuta}")
    public List<Parada> listarPorRuta(@PathVariable int idRuta) {
        return servicio.listarPorRuta(idRuta);
    }

    @PostMapping("/")
    public Parada agregar(@RequestBody ParadaDTO dto) {
        return servicio.agregar(dto);
    }

    @PutMapping("/")
    public Parada modificar(@RequestBody ParadaDTO dto) {
        return servicio.modificar(dto);
    }

    @DeleteMapping("/{id}")
    public boolean eliminar(@PathVariable int id) {
        return servicio.eliminar(id);
    }
}
