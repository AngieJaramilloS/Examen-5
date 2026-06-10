package rutasturisticas.api.infraestructura.repositorios;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import rutasturisticas.api.dominio.entidades.Parada;

@Repository
public interface IParadaRepositorio extends JpaRepository<Parada, Integer> {
    // Listar paradas de una ruta ordenadas por el campo orden
    List<Parada> findByRutaIdOrderByOrden(int idRuta);
}
