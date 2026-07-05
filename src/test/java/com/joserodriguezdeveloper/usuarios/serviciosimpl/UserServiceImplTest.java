package com.joserodriguezdeveloper.usuarios.serviciosimpl;

import com.joserodriguezdeveloper.usuarios.dto.RegisterRequest;
import com.joserodriguezdeveloper.usuarios.dto.RegisterResponse;
import com.joserodriguezdeveloper.usuarios.dto.UserUpdateRequest;
import com.joserodriguezdeveloper.usuarios.dto.rol.UserDTO;
import com.joserodriguezdeveloper.usuarios.modelo.Roles;
import com.joserodriguezdeveloper.usuarios.modelo.User;
import com.joserodriguezdeveloper.usuarios.repositorio.RolesRepository;
import com.joserodriguezdeveloper.usuarios.repositorio.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UserServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private RolesRepository rolesRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserServiceImpl userService;

    private User user;
    private Roles userRole;
    private LocalDateTime fechaRegistro;

    @BeforeEach
    void setUp() {
        fechaRegistro = LocalDateTime.of(2026, 7, 2, 22, 0);
        userRole = new Roles();
        userRole.setIdRol(1L);
        userRole.setName("ROLE_USER");

        user = new User();
        user.setId(1L);
        user.setUsername("testuser");
        user.setEmail("test@example.com");
        user.setPassword("encodedPassword");
        user.setFecharegistro(fechaRegistro);
        user.setRoles(new HashSet<>(Collections.singletonList(userRole)));
    }

    @Test
    void testListarUsuarios() {
        when(userRepository.findAll()).thenReturn(Collections.singletonList(user));

        List<UserDTO> result = userService.listarUsuarios();

        assertNotNull(result);
        assertEquals(1, result.size());
        UserDTO dto = result.get(0);
        assertEquals(user.getId(), dto.getId());
        assertEquals(user.getUsername(), dto.getNombre());
        assertEquals(user.getEmail(), dto.getEmail());
        assertEquals("ROLE_USER", dto.getNombreRol());
        assertEquals(fechaRegistro, dto.getFecharegistro());

        verify(userRepository, times(1)).findAll();
    }

    @Test
    void testGuardarUsuario() {
        RegisterRequest req = new RegisterRequest("testuser", "test@example.com", "password123", "ROLE_USER");

        when(userRepository.findByEmail(req.email())).thenReturn(Optional.empty());
        when(rolesRepository.findByName("ROLE_USER")).thenReturn(Optional.of(userRole));
        when(passwordEncoder.encode(req.password())).thenReturn("encodedPassword");
        when(userRepository.save(any(User.class))).thenReturn(user);

        RegisterResponse response = userService.guardarUsuario(req);

        assertNotNull(response);
        assertEquals(user.getId(), response.id());
        assertEquals(user.getUsername(), response.username());
        assertEquals(fechaRegistro, response.fecharegistro());

        verify(userRepository, times(1)).save(any(User.class));
    }

    @Test
    void testActualizarUsuario() {
        UserUpdateRequest req = new UserUpdateRequest("updateduser", "newpassword", "ROLE_USER");

        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(rolesRepository.findByName("ROLE_USER")).thenReturn(Optional.of(userRole));
        when(passwordEncoder.encode(req.password())).thenReturn("newEncodedPassword");

        User updatedUser = new User();
        updatedUser.setId(1L);
        updatedUser.setUsername("updateduser");
        updatedUser.setEmail("test@example.com");
        updatedUser.setPassword("newEncodedPassword");
        updatedUser.setFecharegistro(fechaRegistro);
        updatedUser.setRoles(new HashSet<>(Collections.singletonList(userRole)));

        when(userRepository.save(any(User.class))).thenReturn(updatedUser);

        RegisterResponse response = userService.actualizarUsuario(1L, req);

        assertNotNull(response);
        assertEquals(1L, response.id());
        assertEquals("updateduser", response.username());
        assertEquals(fechaRegistro, response.fecharegistro());

        verify(userRepository, times(1)).save(any(User.class));
    }
}
