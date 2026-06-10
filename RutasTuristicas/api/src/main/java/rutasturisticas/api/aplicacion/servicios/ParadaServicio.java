package rutasturisticas.api.aplicacion.servicios;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import rutasturisticas.api.dominio.dtos.ParadaDTO;
import rutasturisticas.api.dominio.entidades.Parada;
import rutasturisticas.api.dominio.entidades.Ruta;
import rutasturisticas.api.infraestructura.repositorios.IParadaRepositorio;
import rutasturisticas.api.infraestructura.repositorios.IRutaRepositorio;

@Service
public class ParadaServicio {

    @Autowired
    private IParadaRepositorio repositorio;

    @Autowired
    private IRutaRepositorio rutaRepositorio;

    public List<Parada> listar() {
        return repositorio.findAll();
    }

    public Parada get(int id) {
        return repositorio.findById(id).get();
    }

    public List<Parada> listarPorRuta(int idRuta) {
        return repositorio.findByRutaIdOrderByOrden(idRuta);
    }

    public Parada agregar(ParadaDTO dto) {
        Ruta ruta = rutaRepositorio.findById(dto.getIdRuta()).get();
        Parada parada = new Parada(0, dto.getOrden(), dto.getNombre(), ruta,
                dto.getLongitud(), dto.getLatitud(), dto.getTiempo(), dto.getDescripcion());
        return repositorio.save(parada);
    }

    public Parada modificar(ParadaDTO dto) {
        if (!repositorio.findById(dto.getId()).isPresent()) return null;
        Ruta ruta = rutaRepositorio.findById(dto.getIdRuta()).get();
        Parada parada = new Parada(dto.getId(), dto.getOrden(), dto.getNombre(), ruta,
                dto.getLongitud(), dto.getLatitud(), dto.getTiempo(), dto.getDescripcion());
        return repositorio.save(parada);
    }

    public boolean eliminar(int id) {
        try {
            repositorio.deleteById(id);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
