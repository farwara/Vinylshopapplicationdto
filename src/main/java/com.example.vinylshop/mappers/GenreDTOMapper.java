package com.example.vinylshop.mappers;

import com.example.vinylshop.dtos.genre.GenreRequestDTO;
import com.example.vinylshop.dtos.genre.GenreResponseDTO;
import com.example.vinylshop.entities.GenreEntity;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class GenreDTOMapper implements DTOMapper<GenreResponseDTO, GenreRequestDTO, GenreEntity> {

    @Override
    public GenreResponseDTO mapToDto(GenreEntity model) {
        GenreResponseDTO dto = new GenreResponseDTO();

        dto.setId(model.getId());
        dto.setName(model.getName());
        dto.setDescription(model.getDescription());

        return dto;
    }

    @Override
    public List<GenreResponseDTO> mapToDto(List<GenreEntity> models) {
        return models.stream()
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public GenreEntity mapToEntity(GenreRequestDTO dto) {
        GenreEntity entity = new GenreEntity();

        entity.setName(dto.getName());
        entity.setDescription(dto.getDescription());

        return entity;
    }
}