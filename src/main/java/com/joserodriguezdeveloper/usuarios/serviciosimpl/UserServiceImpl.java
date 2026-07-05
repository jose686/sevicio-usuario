package com.joserodriguezdeveloper.usuarios.serviciosimpl;

import com.joserodriguezdeveloper.usuarios.dto.RegisterRequest;
import com.joserodriguezdeveloper.usuarios.dto.RegisterResponse;
import com.joserodriguezdeveloper.usuarios.dto.UserUpdateRequest;
import com.joserodriguezdeveloper.usuarios.dto.rol.UserDTO;
import com.joserodriguezdeveloper.usuarios.modelo.Roles;
import com.joserodriguezdeveloper.usuarios.modelo.User;
import com.joserodriguezdeveloper.usuarios.repositorio.RolesRepository;
import com.joserodriguezdeveloper.usuarios.repositorio.UserRepository;
import com.joserodriguezdeveloper.usuarios.servicios.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements IUserService {

    private final UserRepository userRepository;
    private final RolesRepository rolesRepository;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public UserServiceImpl(UserRepository userRepository, RolesRepository rolesRepository,
            PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.rolesRepository = rolesRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public List<UserDTO> listarUsuarios() {
        return userRepository.findAll().stream()
                .map(user -> {
                    String nombresDeRoles = user.getRoles().stream()
                            .map(rol -> rol.getName())
                            .collect(Collectors.joining(", "));

                    return new UserDTO(
                            user.getId(),
                            user.getUsername(),
                            user.getEmail(),
                            nombresDeRoles.isEmpty() ? "SIN_ROL" : nombresDeRoles,
                            user.getFecharegistro());
                })
                .collect(Collectors.toList());
    }

    @Override
    public Optional<User> buscarPorId(Long id) {
        return userRepository.findById(id);
    }

    @Override
    public Optional<User> buscarPorUsername(String username) {
        return userRepository.findByUsername(username);
    }

    @Override
    public RegisterResponse guardarUsuario(RegisterRequest req) {
        if (userRepository.findByEmail(req.email()).isPresent()) {
            throw new RuntimeException("Error: El correo electrónico ya está registrado.");
        }

        User u = new User();
        u.setUsername(req.username());
        u.setEmail(req.email());
        u.setPassword(passwordEncoder.encode(req.password()));

        Set<Roles> roles = new HashSet<>();

        if (req.roleName() != null && !req.roleName().isEmpty()) {
            Roles adminSelectedRole = rolesRepository.findByName(req.roleName())
                    .orElseThrow(() -> new RuntimeException("Error: Rol no encontrado."));
            roles.add(adminSelectedRole);
        } else {
            Roles defaultRole = rolesRepository.findByName("ROLE_USER")
                    .orElseThrow(() -> new RuntimeException("Error: Rol por defecto no encontrado."));
            roles.add(defaultRole);
        }

        u.setRoles(roles);
        User saved = userRepository.save(u);

        return new RegisterResponse(saved.getId(), saved.getUsername(), saved.getFecharegistro());
    }

    @Override
    public User cambiarEmail(String emailActual, String nuevoEmail) {

        if (userRepository.findByEmail(nuevoEmail).isPresent()) {
            throw new RuntimeException("Error: El correo electrónico ya está registrado por otro usuario.");
        }
        User user = userRepository.findByEmail(emailActual).orElseThrow();
        user.setEmail(nuevoEmail);
        return userRepository.save(user);
    }

    @Override
    public void eliminarUsuario(Long id) {
        userRepository.deleteById(id);
    }

    @Override
    public RegisterResponse actualizarUsuario(Long id, UserUpdateRequest req) {
        User u = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Error: Usuario no encontrado en el sistema"));
        if (req.username() != null && !req.username().isBlank()) {
            u.setUsername(req.username());
        }
        if (req.password() != null && !req.password().isBlank()) {
            if (req.password().length() < 6) {
                throw new RuntimeException("La contraseña es demasiado corta (mínimo 6 caracteres)");
            }
            u.setPassword(passwordEncoder.encode(req.password()));
        }

        if (req.roleName() != null && !req.roleName().isBlank()) {
            Roles nuevoRol = rolesRepository.findByName(req.roleName())
                    .orElseThrow(() -> new RuntimeException("Error: Rol no encontrado en la base de datos."));

            Set<Roles> roles = new HashSet<>();
            roles.add(nuevoRol);
            u.setRoles(roles);
        }

        User saved = userRepository.save(u);
        return new RegisterResponse(saved.getId(), saved.getUsername(), saved.getFecharegistro());
    }
}
