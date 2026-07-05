package com.joserodriguezdeveloper.usuarios.dto.rol;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDTO {
    private Long id;
    private String nombre;
    private String email;
    private String nombreRol;
    private LocalDateTime fecharegistro;

}