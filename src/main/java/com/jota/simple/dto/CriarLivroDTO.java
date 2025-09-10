package com.jota.simple.dto;

public record CriarLivroDTO(
        String titulo,
        String autor,
        int anoPublicacao,
        Long idUsuario
) {
}
