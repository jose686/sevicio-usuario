package com.joserodriguezdeveloper.usuarios.servicios;



import com.joserodriguezdeveloper.usuarios.dto.RegisterRequest;
import com.joserodriguezdeveloper.usuarios.dto.RegisterResponse;
import com.joserodriguezdeveloper.usuarios.dto.UserUpdateRequest;
import com.joserodriguezdeveloper.usuarios.dto.rol.UserDTO;
import com.joserodriguezdeveloper.usuarios.modelo.User;

import java.util.List;
import java.util.Optional;

public interface IUserService {
    List<UserDTO> listarUsuarios();
    Optional<User> buscarPorId(Long id);
    Optional<User> buscarPorUsername(String username);

    RegisterResponse guardarUsuario(RegisterRequest req);


    User cambiarEmail(String emailActual, String nuevoEmail);

    void eliminarUsuario(Long id);


    RegisterResponse actualizarUsuario(Long id, UserUpdateRequest req);
}
