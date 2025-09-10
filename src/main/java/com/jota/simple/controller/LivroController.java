package com.jota.simple.controller;

import com.jota.simple.dto.CriarLivroDTO;
import com.jota.simple.dto.LivroDTO;
import com.jota.simple.model.Livro;
import com.jota.simple.model.Usuario;
import com.jota.simple.repository.LivroRepository;
import com.jota.simple.repository.UsuarioRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/livros")
public class LivroController {

    private final LivroRepository livroRepository;
    private final UsuarioRepository usuarioRepository;

    public LivroController(LivroRepository livroRepository, UsuarioRepository usuarioRepository) {
        this.livroRepository = livroRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @GetMapping
    public List<LivroDTO> getLivros() {
        return livroRepository.findAll().stream()
            .map(LivroDTO::fromModel)
            .toList();
    }

    @PostMapping
    public ResponseEntity<LivroDTO> createLivro(@RequestBody CriarLivroDTO dto) {
        Livro livro = new Livro();
        livro.setTitulo(dto.titulo());
        livro.setAutor(dto.autor());
        livro.setAnoPublicacao(dto.anoPublicacao());
        Usuario usuario = usuarioRepository.getReferenceById(dto.idUsuario());
        livro.setUsuario(usuario);
        livroRepository.save(livro);
        return ResponseEntity.status(201).body(LivroDTO.fromModel(livro));
    }

    @PutMapping("/{id}")
    public ResponseEntity<LivroDTO> updateLivro(@PathVariable Long id, @RequestBody CriarLivroDTO dto) {
        return livroRepository.findById(id)
            .map(livro -> {
                livro.setTitulo(dto.titulo());
                livro.setAutor(dto.autor());
                livro.setAnoPublicacao(dto.anoPublicacao());
                livroRepository.save(livro);
                return ResponseEntity.ok(LivroDTO.fromModel(livro));
            })
            .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLivro(@PathVariable Long id) {
        Livro livro = livroRepository.getReferenceById(id);
        livroRepository.delete(livro);
        return ResponseEntity.noContent().build();
    }

}
