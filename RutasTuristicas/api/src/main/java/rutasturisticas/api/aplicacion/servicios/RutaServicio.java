package rutasturisticas.api.aplicacion.servicios;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import rutasturisticas.api.dominio.dtos.RutaDTO;
import rutasturisticas.api.dominio.entidades.Ciudad;
import rutasturisticas.api.dominio.entidades.Ruta;
import rutasturisticas.api.dominio.entidades.Tipo;
import rutasturisticas.api.infraestructura.repositorios.ICiudadRepositorio;
import rutasturisticas.api.infraestructura.repositorios.IRutaRepositorio;
import rutasturisticas.api.infraestructura.repositorios.ITipoRepositorio;

@Service
public class RutaServicio {

    @Autowired
    private IRutaRepositorio repositorio;

    @Autowired
    private ICiudadRepositorio ciudadRepositorio;

    @Autowired
    private ITipoRepositorio tipoRepositorio;

    public List<Ruta> listar() {
        return repositorio.findAll();
    }

    public Ruta get(int id) {
        return repositorio.findById(id).get();
    }

    public List<Ruta> listarPorCiudad(int idCiudad) {
        return repositorio.findByCiudadId(idCiudad);
    }

    public Ruta agregar(RutaDTO dto) {
        Ciudad ciudad = ciudadRepositorio.findById(dto.getIdCiudad()).get();
        Tipo tipo = tipoRepositorio.findById(dto.getIdTipo()).get();
        Ruta ruta = new Ruta(0, dto.getNombre(), dto.getDescripcion(), ciudad, tipo);
        return repositorio.save(ruta);
    }

    public Ruta modificar(RutaDTO dto) {
        if (!repositorio.findById(dto.getId()).isPresent()) return null;
        Ciudad ciudad = ciudadRepositorio.findById(dto.getIdCiudad()).get();
        Tipo tipo = tipoRepositorio.findById(dto.getIdTipo()).get();
        Ruta ruta = new Ruta(dto.getId(), dto.getNombre(), dto.getDescripcion(), ciudad, tipo);
        return repositorio.save(ruta);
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
