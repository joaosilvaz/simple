package com.jota.simple.dto;

import com.jota.simple.model.Usuario;

import java.util.List;

public record UsuarioDTO(
    Long id,
    String nome,
    int idade,
    List<LivroDTO> livros
) {
    public static UsuarioDTO fromModel(Usuario usuario) {
        List<LivroDTO> livrosDTO = usuario.getLivros().stream()
            .map(LivroDTO::fromModel)
            .toList();
        return new UsuarioDTO(usuario.getId(), usuario.getNome(), usuario.getIdade(), livrosDTO);
    }
}
