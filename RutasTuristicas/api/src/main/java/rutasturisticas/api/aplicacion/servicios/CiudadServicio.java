package rutasturisticas.api.aplicacion.servicios;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import rutasturisticas.api.dominio.entidades.Ciudad;
import rutasturisticas.api.dominio.entidades.Pais;
import rutasturisticas.api.infraestructura.repositorios.ICiudadRepositorio;
import rutasturisticas.api.infraestructura.repositorios.IPaisRepositorio;

@Service
public class CiudadServicio {

    @Autowired
    private ICiudadRepositorio repositorio;

    @Autowired
    private IPaisRepositorio paisRepositorio;

    public List<Ciudad> listar() {
        return repositorio.findAll();
    }

    public Ciudad get(int id) {
        return repositorio.findById(id).get();
    }

    // Recibe la entidad Ciudad con pais.id ya seteado (el frontend envía {pais:{id:X}})
    public Ciudad agregar(Ciudad ciudad) {
        ciudad.setId(0);
        Pais pais = paisRepositorio.findById(ciudad.getPais().getId()).get();
        ciudad.setPais(pais);
        return repositorio.save(ciudad);
    }

    public Ciudad modificar(Ciudad ciudad) {
        if (!repositorio.findById(ciudad.getId()).isPresent()) return null;
        Pais pais = paisRepositorio.findById(ciudad.getPais().getId()).get();
        ciudad.setPais(pais);
        return repositorio.save(ciudad);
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
