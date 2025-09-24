package es.cesguiro.repository;

import es.cesguiro.repository.entity.AuthorEntity;
import es.cesguiro.service.dto.AuthorDto;

import java.util.Optional;

public interface AuthorRepository {

    Optional<AuthorEntity> findBySlug(String slug);

    AuthorEntity create(AuthorEntity authorEntity);

}
