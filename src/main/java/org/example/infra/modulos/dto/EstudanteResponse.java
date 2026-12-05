package org.example.infra.modulos.dto;

public record EstudanteResponse(
        Long id,
        String nome,
        String email,
        String senha
) {
}
