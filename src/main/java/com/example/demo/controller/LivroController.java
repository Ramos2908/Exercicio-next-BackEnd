package com.example.demo.controller;

import com.example.demo.dto.LivroDto;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/livros")
public class LivroController {
    private final List<LivroDto> livros = new ArrayList<>();

    @PostMapping
    public LivroDto cadastrarLivro(@RequestBody LivroDto livro) {
        livros.add(livro);
        System.out.println("Livro cadastrado: " + livro.getTitulo());
        return livro;
    }

    @GetMapping
    public List<LivroDto> listarLivros() {
        return livros;
    }
}
