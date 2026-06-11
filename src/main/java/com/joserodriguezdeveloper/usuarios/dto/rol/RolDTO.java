package com.joserodriguezdeveloper.usuarios.dto.rol;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RolDTO {
    private Long idRol;
    private String name;
}