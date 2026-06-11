package com.joserodriguezdeveloper.usuarios.servicios;



import com.joserodriguezdeveloper.usuarios.dto.rol.RolDTO;
import com.joserodriguezdeveloper.usuarios.modelo.Roles;

import java.util.List;
import java.util.Optional;

public interface IRolesService {
    List<RolDTO> listarTodos();
    Optional<Roles> buscarPorNombre(String nombre);
    void eliminar(Long id);

    RolDTO guardar(RolDTO rolDTO);
}
