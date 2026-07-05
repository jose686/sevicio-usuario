package com.joserodriguezdeveloper.usuarios.serviciosimpl;

import com.joserodriguezdeveloper.usuarios.dto.RegisterRequest;
import com.joserodriguezdeveloper.usuarios.dto.RegisterResponse;
import com.joserodriguezdeveloper.usuarios.dto.rol.UserDTO;
import com.joserodriguezdeveloper.usuarios.modelo.User;
import com.joserodriguezdeveloper.usuarios.repositorio.UserRepository;
import com.joserodriguezdeveloper.usuarios.servicios.IUserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
public class UserServiceIntegrationTest {

    @Autowired
    private IUserService userService;

    @Autowired
    private UserRepository userRepository;

    @Test
    public void testGuardarUsuario() {
        // Given
        String uniqueEmail = "integration_test_" + System.currentTimeMillis() + "@example.com";
        String username = "integration_user";
        RegisterRequest request = new RegisterRequest(username, uniqueEmail, "password123", "ROLE_USER");

        // When
        RegisterResponse response = userService.guardarUsuario(request);

        // Then
        assertNotNull(response);
        assertNotNull(response.id());
        assertEquals(username, response.username());
        assertNotNull(response.fecharegistro());

        // Verify it was actually written to the real database
        Optional<User> foundUserOpt = userRepository.findById(response.id());
        assertTrue(foundUserOpt.isPresent());
        User foundUser = foundUserOpt.get();
        assertEquals(uniqueEmail, foundUser.getEmail());
        assertEquals(response.fecharegistro(), foundUser.getFecharegistro());
    }

    @Test
    public void testListarUsuarios() {
        // Given
        String uniqueEmail = "list_integration_test_" + System.currentTimeMillis() + "@example.com";
        RegisterRequest request = new RegisterRequest("list_user", uniqueEmail, "password123", "ROLE_USER");
        RegisterResponse savedResponse = userService.guardarUsuario(request);

        // When
        List<UserDTO> list = userService.listarUsuarios();

        // Then
        assertNotNull(list);
        assertFalse(list.isEmpty());

        // Find the saved user in the returned list
        UserDTO matchedUser = list.stream()
                .filter(u -> u.getId().equals(savedResponse.id()))
                .findFirst()
                .orElse(null);

        assertNotNull(matchedUser, "El usuario guardado debería estar en la lista de usuarios recuperados");
        assertEquals("list_user", matchedUser.getNombre());
        assertEquals(uniqueEmail, matchedUser.getEmail());
        assertEquals(savedResponse.fecharegistro(), matchedUser.getFecharegistro());
    }
}
