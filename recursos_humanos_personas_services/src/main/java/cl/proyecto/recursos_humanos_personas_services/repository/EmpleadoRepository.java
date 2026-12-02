package cl.proyecto.recursos_humanos_personas_services.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import cl.proyecto.recursos_humanos_personas_services.model.Empleado;

public interface EmpleadoRepository extends JpaRepository<Empleado, Integer> {

    Optional<Empleado> findByCorreo(String correo);  
}
