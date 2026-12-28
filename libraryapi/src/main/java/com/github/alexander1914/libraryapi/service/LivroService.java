package com.github.alexander1914.libraryapi.service;

import com.github.alexander1914.libraryapi.model.Livro;
import com.github.alexander1914.libraryapi.repository.LivroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LivroService {

    private final LivroRepository livroRepository;

    public Livro salvar(Livro livro){
        return livroRepository.save(livro);
    }
}
