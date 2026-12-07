package org.example.infra.modulos.dto;

public record EstudanteRequest(
        String nome,
        String email,
        String senha
)
{
}
