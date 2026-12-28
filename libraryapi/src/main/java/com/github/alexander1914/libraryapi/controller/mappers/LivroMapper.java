package com.github.alexander1914.libraryapi.controller.mappers;

import com.github.alexander1914.libraryapi.controller.dto.CadastroLivroDTO;
import com.github.alexander1914.libraryapi.model.Livro;
import com.github.alexander1914.libraryapi.repository.AutorRepository;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.beans.factory.annotation.Autowired;

@Mapper(componentModel = "spring")
public abstract class LivroMapper {

    @Autowired
    AutorRepository autorRepository;

    @Mapping(target = "autor", expression = "java( autorRepository.findById(cadastroLivroDTO.idAutor()).orElse(null) )")
    public abstract Livro toEntity(CadastroLivroDTO cadastroLivroDTO);
}
