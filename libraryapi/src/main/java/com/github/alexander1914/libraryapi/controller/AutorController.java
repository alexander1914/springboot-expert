package com.github.alexander1914.libraryapi.controller;

import com.github.alexander1914.libraryapi.controller.dto.AutorDTO;
import com.github.alexander1914.libraryapi.controller.dto.ErroRespostaDTO;
import com.github.alexander1914.libraryapi.exceptions.OperacaoNaoPermitidaException;
import com.github.alexander1914.libraryapi.exceptions.RegistroDuplicadoException;
import com.github.alexander1914.libraryapi.model.Autor;
import com.github.alexander1914.libraryapi.service.AutorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/autores")
/// http://localhost:8080/autores
@RequiredArgsConstructor
public class AutorController {

    private final AutorService autorService;

    /// EntryPoints
    @PostMapping
    public ResponseEntity<Object> salvar(@RequestBody @Valid AutorDTO autorDTO) {
        try {
            Autor autorEntidade = autorDTO.mapearParaAutor();

            autorService.salvarAutor(autorEntidade);

            URI location = ServletUriComponentsBuilder
                    .fromCurrentRequest()
                    .path("/{id}")
                    .buildAndExpand(autorEntidade.getId())
                    .toUri();

            return ResponseEntity.created(location).build();
        } catch (RegistroDuplicadoException e) {
            ErroRespostaDTO erroRespostaDTO = ErroRespostaDTO.conflito(e.getMessage());
            return ResponseEntity.status(erroRespostaDTO.status()).body(erroRespostaDTO);
        }

    }

    @GetMapping("{id}")
    public ResponseEntity<AutorDTO> obterDetalhes(@PathVariable("id") String id) {

        UUID idAutor = UUID.fromString(id);

        Optional<Autor> autorOptional = autorService.obterPorId(idAutor);

        if (autorOptional.isPresent()) {
            Autor autor = autorOptional.get();
            AutorDTO autorDTO = new AutorDTO(
                    autor.getId(),
                    autor.getNome(),
                    autor.getDataNascimento(),
                    autor.getNacionalidade());
            return ResponseEntity.ok(autorDTO);
        }

        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Object> deletar(@PathVariable("id") String id) {

        try {
            UUID idAutor = UUID.fromString(id);

            Optional<Autor> autorOptional = autorService.obterPorId(idAutor);

            if (autorOptional.isEmpty()) {
                return ResponseEntity.notFound().build();
            }

            autorService.deletar(autorOptional.get());

            return ResponseEntity.noContent().build();
        } catch (OperacaoNaoPermitidaException e) {
            ErroRespostaDTO erroRespostaDTO = ErroRespostaDTO.respostaPadrao(e.getMessage());
            return ResponseEntity.status(erroRespostaDTO.status()).body(erroRespostaDTO);
        }


    }

    @GetMapping
    public ResponseEntity<List<AutorDTO>> pesquisar(
            @RequestParam(value = "nome", required = false) String nome,
            @RequestParam(value = "nacionalidade", required = false) String nacionalidade) {

        List<Autor> resultado = autorService.pesquisaByExample(nome, nacionalidade);

        List<AutorDTO> listaAutores = resultado
                .stream()
                .map(autor -> new AutorDTO(
                        autor.getId(), autor.getNome(), autor.getDataNascimento(), autor.getNacionalidade()
                ))
                .collect(Collectors.toList());

        return ResponseEntity.ok(listaAutores);
    }

    @PutMapping("{id}")
    public ResponseEntity<Object> atualizar(
            @PathVariable("id") String id,
            @RequestBody @Valid AutorDTO autorDTO) {

        try {

            UUID idAutor = UUID.fromString(id);
            Optional<Autor> autorOptional = autorService.obterPorId(idAutor);

            if (autorOptional.isEmpty()) {
                return ResponseEntity.notFound().build();
            }

            Autor autor = autorOptional.get();
            autor.setNome(autorDTO.nome());
            autor.setNacionalidade(autorDTO.nacionalidade());
            autor.setDataNascimento(autorDTO.dataNascimento());

            autorService.atualizar(autor);

            return ResponseEntity.noContent().build();
        } catch (RegistroDuplicadoException e) {
            ErroRespostaDTO erroRespostaDTO = ErroRespostaDTO.conflito(e.getMessage());
            return ResponseEntity.status(erroRespostaDTO.status()).body(erroRespostaDTO);
        }


    }
}
