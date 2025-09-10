package com.jota.simple.dto;

import com.jota.simple.model.Livro;

public record LivroDTO(
    Long id,
    String titulo,
    String autor,
    Integer anoPublicacao
) {
    public static LivroDTO fromModel(Livro livro) {
        return new LivroDTO(livro.getId(), livro.getTitulo(), livro.getAutor(), livro.getAnoPublicacao());
    }
}
