package com.joserodriguezdeveloper.usuarios.dto;

public record RegisterRequest(String username, String email, String password, String roleName) {
}