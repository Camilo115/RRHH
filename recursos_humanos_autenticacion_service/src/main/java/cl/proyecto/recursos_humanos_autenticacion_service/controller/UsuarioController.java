package cl.proyecto.recursos_humanos_autenticacion_service.controller;

import java.util.List;
import java.util.Map;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import cl.proyecto.recursos_humanos_autenticacion_service.model.Usuario;
import cl.proyecto.recursos_humanos_autenticacion_service.repository.UsuarioRepository;

@RestController
@RequestMapping ("/usuario")
public class UsuarioController {
    
    private UsuarioRepository usuarioRespository;

    public UsuarioController(UsuarioRepository usuarioRespository) {
        this.usuarioRespository = usuarioRespository;
    }

    @GetMapping("/autorizar")
    public Map<String, String> obtenerPerfil(@AuthenticationPrincipal Jwt jwt) {

        return Map.of(
                "correo", jwt.getSubject(),
                "mensaje", "Acceso autorizado");
    }

    @GetMapping("/usuarios")
    public ResponseEntity<?> obtenerUsuarios(){
        try{
         List<Usuario> usuarios = usuarioRespository.findAll();
         return ResponseEntity.ok(usuarios);
        }catch(Exception e){
           return ResponseEntity.status(500).body("Error al intentar traer lista de usuarios");
        }
    }
}
