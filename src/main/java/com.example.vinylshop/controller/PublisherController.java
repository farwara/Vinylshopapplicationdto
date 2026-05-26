package com.example.vinylshop.controller;

import com.example.vinylshop.dtos.publisher.PublisherRequestDTO;
import com.example.vinylshop.dtos.publisher.PublisherResponseDTO;
import com.example.vinylshop.services.PublisherService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/publishers")
public class PublisherController {

    private final PublisherService publisherService;

    public PublisherController(PublisherService publisherService) {
        this.publisherService = publisherService;
    }

    @GetMapping
    public ResponseEntity<List<PublisherResponseDTO>> getAllPublishers() {
        return ResponseEntity.ok(publisherService.getAllPublishers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PublisherResponseDTO> getPublisherById(@PathVariable Long id) {
        return ResponseEntity.ok(publisherService.getPublisherById(id));
    }

    @PostMapping
    public ResponseEntity<PublisherResponseDTO> createPublisher(
            @RequestBody @Valid PublisherRequestDTO publisherDTO) {

        PublisherResponseDTO newPublisher =
                publisherService.createPublisher(publisherDTO);

        return ResponseEntity
                .created(URI.create("/publishers/" + newPublisher.getId()))
                .body(newPublisher);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PublisherResponseDTO> updatePublisher(
            @PathVariable Long id,
            @RequestBody @Valid PublisherRequestDTO publisherDTO) {

        return ResponseEntity.ok(
                publisherService.updatePublisher(id, publisherDTO)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePublisher(@PathVariable Long id) {

        publisherService.deletePublisher(id);

        return ResponseEntity.noContent().build();
    }
}