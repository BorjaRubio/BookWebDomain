package es.cesguiro.service;

import es.cesguiro.service.dto.AuthorDto;

import java.util.List;
import java.util.Optional;

public interface AuthorService {

    List<AuthorDto> getAll();

    Optional<AuthorDto> findBySlug(String slug);

    AuthorDto getBySlug(String slug);

    AuthorDto create(AuthorDto authorDto);

    AuthorDto update(AuthorDto authorDto);

    int delete(String slug);
}
