package com.example.vinylshop.services;

import com.example.vinylshop.dtos.genre.GenreRequestDTO;
import com.example.vinylshop.dtos.genre.GenreResponseDTO;
import com.example.vinylshop.entities.GenreEntity;
import com.example.vinylshop.exceptions.RecordNotFoundException;
import com.example.vinylshop.mappers.GenreDTOMapper;
import com.example.vinylshop.repositories.GenreRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GenreService {

    private final GenreRepository genreRepository;
    private final GenreDTOMapper genreDTOMapper;

    public GenreService(GenreRepository genreRepository,
                        GenreDTOMapper genreDTOMapper) {

        this.genreRepository = genreRepository;
        this.genreDTOMapper = genreDTOMapper;
    }

    public List<GenreResponseDTO> getAllGenres() {
        return genreDTOMapper.mapToDto(genreRepository.findAll());
    }

    public GenreResponseDTO getGenreById(Long id) {

        GenreEntity genre = genreRepository.findById(id)
                .orElseThrow(() ->
                        new RecordNotFoundException("Genre not found with id: " + id));

        return genreDTOMapper.mapToDto(genre);
    }

    public GenreResponseDTO createGenre(GenreRequestDTO dto) {

        GenreEntity genre = genreDTOMapper.mapToEntity(dto);

        GenreEntity savedGenre = genreRepository.save(genre);

        return genreDTOMapper.mapToDto(savedGenre);
    }

    public GenreResponseDTO updateGenre(Long id,
                                        GenreRequestDTO dto) {

        GenreEntity genre = genreRepository.findById(id)
                .orElseThrow(() ->
                        new RecordNotFoundException("Genre not found with id: " + id));

        genre.setName(dto.getName());
        genre.setDescription(dto.getDescription());

        GenreEntity updatedGenre = genreRepository.save(genre);

        return genreDTOMapper.mapToDto(updatedGenre);
    }

    public void deleteGenre(Long id) {

        GenreEntity genre = genreRepository.findById(id)
                .orElseThrow(() ->
                        new RecordNotFoundException("Genre not found with id: " + id));

        genreRepository.delete(genre);
    }
}