package cl.proyecto.recursos_humanos_personas_services.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import cl.proyecto.recursos_humanos_personas_services.model.Empleado;
import cl.proyecto.recursos_humanos_personas_services.repository.EmpleadoRepository;

@RestController 
@RequestMapping("/empleado")
public class EmpleadoController {

    private EmpleadoRepository empleadoRepository;

    public EmpleadoController(EmpleadoRepository empleadoRepository) {
        this.empleadoRepository = empleadoRepository;
    }

    @GetMapping("/buscarPorCorreo")
    public ResponseEntity<Empleado> buscarPorCorreo(@RequestParam String correo){
         return empleadoRepository.findByCorreo(correo).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    
}
