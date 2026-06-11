package com.joserodriguezdeveloper.usuarios.controlador;


import com.joserodriguezdeveloper.usuarios.dto.RegisterRequest;
import com.joserodriguezdeveloper.usuarios.dto.RegisterResponse;
import com.joserodriguezdeveloper.usuarios.dto.UserUpdateRequest;
import com.joserodriguezdeveloper.usuarios.dto.rol.UserDTO;
import com.joserodriguezdeveloper.usuarios.servicios.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UserController {



    private IUserService userService;

    @Autowired
    public UserController(IUserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<List<UserDTO>> listarTodos() {
        List<UserDTO> usuarios = userService.listarUsuarios();
        if (usuarios.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(usuarios);
    }


    @PostMapping
    public ResponseEntity<RegisterResponse> crearUsuario(@RequestBody RegisterRequest registro) {
        RegisterResponse respuesta = userService.guardarUsuario(registro);
        return ResponseEntity.ok(respuesta);
    }

    @PostMapping("/crear-personal")
    public ResponseEntity<RegisterResponse> crearUsuarioAdmin(@RequestBody RegisterRequest registro) {
        return ResponseEntity.ok(userService.guardarUsuario(registro));
    }

    @PutMapping("/{id}")
    public ResponseEntity<RegisterResponse> actualizarUsuario(@PathVariable Long id, @RequestBody UserUpdateRequest req) {
        return ResponseEntity.ok(userService.actualizarUsuario(id, req));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarUsuario(@PathVariable Long id) {
        userService.eliminarUsuario(id);
        return ResponseEntity.noContent().build(); // Devuelve un código 204 (Éxito sin contenido)
    }
}