package es.cesguiro.service.impl;

import es.cesguiro.exception.InvalidAuthorException;
import es.cesguiro.mapper.AuthorMapper;
import es.cesguiro.model.Author;
import es.cesguiro.repository.AuthorRepository;
import es.cesguiro.repository.entity.AuthorEntity;
import es.cesguiro.service.dto.AuthorDto;
import es.cesguiro.service.AuthorService;

import java.util.List;
import java.util.Optional;

public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepository authorRepository;

    public AuthorServiceImpl(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    @Override
    public List<AuthorDto> getAll() {

        return List.of();
    }


    @Override
    public AuthorDto getBySlug(String slug) {

        return null;
    }

    @Override
    public Optional<AuthorEntity> findBySlug(String slug) {
        return authorRepository.findBySlug(slug);
    }

    @Override
    public AuthorDto create(AuthorDto authorDto) {
        if (authorDto == null) {
            throw new InvalidAuthorException("El objeto AuthorDto no puede ser nulo");
        }
        if (authorDto.name() == null || authorDto.name().isEmpty() || authorDto.slug() == null || authorDto.slug().isBlank()) {
            throw new InvalidAuthorException("El nombre y el slug son obligatorios");
        }
        if (authorRepository.findBySlug(authorDto.slug()).isPresent()) {
            throw new InvalidAuthorException("Ya existe un autor con ese slug");
        }
        Author author = AuthorMapper.getInstance().fromAuthorDtoToAuthor(authorDto);
        AuthorEntity authorEntity = AuthorMapper.getInstance().fromAuthorToAuthorEntity(author);
        AuthorEntity newAuthorEntity = authorRepository.create(authorEntity);
        Author newAuthor = AuthorMapper.getInstance().fromAuthorEntityToAuthor(newAuthorEntity);
        return AuthorMapper.getInstance().fromAuthorToAuthorDto(newAuthor);
    }

    @Override
    public AuthorDto update(AuthorDto authorDto) {
        return null;
    }

    @Override
    public int delete(String slug) {
        return 0;
    }
}
