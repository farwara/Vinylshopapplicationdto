package com.example.vinylshop.mappers;

import com.example.vinylshop.dtos.publisher.PublisherRequestDTO;
import com.example.vinylshop.dtos.publisher.PublisherResponseDTO;
import com.example.vinylshop.entities.PublisherEntity;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PublisherDTOMapper
        implements DTOMapper<PublisherResponseDTO,
        PublisherRequestDTO,
        PublisherEntity> {

    @Override
    public PublisherResponseDTO mapToDto(PublisherEntity model) {

        PublisherResponseDTO dto = new PublisherResponseDTO();

        dto.setId(model.getId());
        dto.setName(model.getName());
        dto.setAddress(model.getAddress());
        dto.setContactDetails(model.getContactDetails());

        return dto;
    }

    @Override
    public List<PublisherResponseDTO> mapToDto(List<PublisherEntity> models) {

        return models.stream()
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public PublisherEntity mapToEntity(PublisherRequestDTO dto) {

        PublisherEntity entity = new PublisherEntity();

        entity.setName(dto.getName());
        entity.setAddress(dto.getAddress());
        entity.setContactDetails(dto.getContactDetails());

        return entity;
    }
}