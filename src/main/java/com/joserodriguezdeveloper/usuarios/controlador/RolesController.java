package com.joserodriguezdeveloper.usuarios.controlador;

import com.joserodriguezdeveloper.usuarios.dto.rol.RolDTO;
import com.joserodriguezdeveloper.usuarios.servicios.IRolesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tiposUsuario") // La ruta que espera tu Python
public class RolesController {

    private final IRolesService rolesService;

    @Autowired
    public RolesController(IRolesService rolesService) {
        this.rolesService = rolesService;
    }

    @GetMapping
    public ResponseEntity<List<RolDTO>> listar() {
        List<RolDTO> roles = rolesService.listarTodos();
        return roles.isEmpty() ? ResponseEntity.noContent().build() : ResponseEntity.ok(roles);
    }
// Añade estos métodos a RolesController.java

    @PostMapping
    public ResponseEntity<RolDTO> crear(@RequestBody RolDTO rolDTO) {
        RolDTO nuevoRol = rolesService.guardar(rolDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoRol);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        rolesService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

}