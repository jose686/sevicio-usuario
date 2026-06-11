package com.joserodriguezdeveloper.usuarios.controlador;

import com.joserodriguezdeveloper.usuarios.dto.*;
import com.joserodriguezdeveloper.usuarios.modelo.User;
import com.joserodriguezdeveloper.usuarios.repositorio.UserRepository;
import com.joserodriguezdeveloper.usuarios.servicios.IUserService;
import com.joserodriguezdeveloper.usuarios.servicios.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final IUserService iUserService;

    @Autowired
    public AuthController(UserRepository userRepository, AuthenticationManager authenticationManager, JwtService jwtService, IUserService iUserService) {
        this.userRepository = userRepository;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.iUserService = iUserService;
    }


    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest req) {
        if (req.email() == null || req.email().isBlank()) {
            return ResponseEntity.badRequest().body("Error: El correo electrónico es obligatorio.");
        }
        if (req.password() == null || req.password().isBlank()) {
            return ResponseEntity.badRequest().body("Error: La contraseña es obligatoria.");
        }
        if (userRepository.findByEmail(req.email()).isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Error: El correo ya está registrado.");
        }
        return ResponseEntity.ok("Usuario registrado con éxito");
    }


    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req) {
        try {

            if (req.email() == null || req.email().isBlank() || req.password() == null || req.password().isBlank()) {
                return ResponseEntity.badRequest().body("Email y contraseña son obligatorios");
            }
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(req.email(), req.password())
            );
            User user = userRepository.findByEmail(req.email())
                    .orElseThrow(() -> new RuntimeException("Error interno al recuperar usuario"));

            String token = jwtService.generateToken(user);
            return ResponseEntity.ok(new LoginResponse(token));

        } catch (BadCredentialsException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Email o contraseña incorrectos");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Ha ocurrido un error inesperado");
        }

    }

    @PutMapping("/update-email")
    public ResponseEntity<?> updateEmail(@RequestBody ChangeEmailRequest req, Authentication auth) {
        try {
            String antiguoEmail = auth.getName();
            User user = iUserService.cambiarEmail(antiguoEmail, req.newEmail());
            String nuevoToken = jwtService.generateToken(user);
            return ResponseEntity.ok(new updateEmailReponse(nuevoToken, user.getEmail()));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    // Endpoint para que el Administrador edite un usuario existente
    @PutMapping("/{id}")
    public ResponseEntity<RegisterResponse> actualizarUsuario(@PathVariable Long id, @RequestBody com.joserodriguezdeveloper.usuarios.dto.UserUpdateRequest req) {

        return ResponseEntity.ok(iUserService.actualizarUsuario(id, req));
    }

}

