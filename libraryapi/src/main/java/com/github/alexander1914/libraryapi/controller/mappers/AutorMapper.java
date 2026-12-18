package com.github.alexander1914.libraryapi.controller.mappers;

import com.github.alexander1914.libraryapi.controller.dto.AutorDTO;
import com.github.alexander1914.libraryapi.model.Autor;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AutorMapper {

    @Mapping(source = "nome", target = "nome")
    @Mapping(source = "dataNascimento", target = "dataNascimento")
    @Mapping(source = "nacionalidade", target = "nacionalidade")
    Autor toEntity(AutorDTO autorDTO);

    AutorDTO toDto(Autor autor);
}
