package com.github.alexander1914.libraryapi.controller;

import com.github.alexander1914.libraryapi.controller.dto.CadastroLivroDTO;
import com.github.alexander1914.libraryapi.controller.dto.ErroRespostaDTO;
import com.github.alexander1914.libraryapi.controller.mappers.LivroMapper;
import com.github.alexander1914.libraryapi.exceptions.RegistroDuplicadoException;
import com.github.alexander1914.libraryapi.model.Livro;
import com.github.alexander1914.libraryapi.service.LivroService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController
@RequestMapping("/livros")
@RequiredArgsConstructor
public class LivroController implements GenericController {

    private final LivroService livroService;
    private final LivroMapper livroMapper;

    @PostMapping
    public ResponseEntity<Object> salvar(@RequestBody @Valid CadastroLivroDTO cadastroLivroDTO){
        try {
            Livro livro = livroMapper.toEntity(cadastroLivroDTO);

            livroService.salvar(livro);

            URI url = gerarHeaderLocation(livro.getId());

            return ResponseEntity.created(url).build();
        } catch (RegistroDuplicadoException e) {
            ErroRespostaDTO erroRespostaDTO = ErroRespostaDTO.conflito(e.getMessage());
            return ResponseEntity.status(erroRespostaDTO.status()).body(erroRespostaDTO);
        }
    }
}
