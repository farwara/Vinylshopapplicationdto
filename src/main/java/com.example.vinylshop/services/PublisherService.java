package com.example.vinylshop.services;

import com.example.vinylshop.dtos.publisher.PublisherRequestDTO;
import com.example.vinylshop.dtos.publisher.PublisherResponseDTO;
import com.example.vinylshop.entities.PublisherEntity;
import com.example.vinylshop.exceptions.RecordNotFoundException;
import com.example.vinylshop.mappers.PublisherDTOMapper;
import com.example.vinylshop.repositories.PublisherRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PublisherService {

    private final PublisherRepository publisherRepository;
    private final PublisherDTOMapper publisherDTOMapper;

    public PublisherService(PublisherRepository publisherRepository, PublisherDTOMapper publisherDTOMapper) {
        this.publisherRepository = publisherRepository;
        this.publisherDTOMapper = publisherDTOMapper;
    }

    public List<PublisherResponseDTO> getAllPublishers() {
        return publisherDTOMapper.mapToDto(publisherRepository.findAll());
    }

    public PublisherResponseDTO getPublisherById(Long id) {
        PublisherEntity publisher = publisherRepository.findById(id)
                .orElseThrow(() -> new RecordNotFoundException("Publisher not found with id: " + id));

        return publisherDTOMapper.mapToDto(publisher);
    }

    public PublisherResponseDTO createPublisher(PublisherRequestDTO dto) {
        PublisherEntity publisher = publisherDTOMapper.mapToEntity(dto);
        PublisherEntity savedPublisher = publisherRepository.save(publisher);
        return publisherDTOMapper.mapToDto(savedPublisher);
    }

    public PublisherResponseDTO updatePublisher(Long id, PublisherRequestDTO dto) {
        PublisherEntity publisher = publisherRepository.findById(id)
                .orElseThrow(() -> new RecordNotFoundException("Publisher not found with id: " + id));

        publisher.setName(dto.getName());
        publisher.setAddress(dto.getAddress());
        publisher.setContactDetails(dto.getContactDetails());

        PublisherEntity updatedPublisher = publisherRepository.save(publisher);
        return publisherDTOMapper.mapToDto(updatedPublisher);
    }

    public void deletePublisher(Long id) {
        PublisherEntity publisher = publisherRepository.findById(id)
                .orElseThrow(() -> new RecordNotFoundException("Publisher not found with id: " + id));

        publisherRepository.delete(publisher);
    }
}