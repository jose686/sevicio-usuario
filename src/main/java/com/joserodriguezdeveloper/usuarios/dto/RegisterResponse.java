package com.joserodriguezdeveloper.usuarios.dto;

import java.time.LocalDateTime;

public record RegisterResponse(Long id, String username, LocalDateTime fecharegistro) {
}