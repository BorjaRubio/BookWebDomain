package es.cesguiro.service.impl;

import es.cesguiro.exception.InvalidAuthorException;
import es.cesguiro.repository.AuthorRepository;
import es.cesguiro.service.dto.AuthorDto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AuthorServiceImplTest {

    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private AuthorServiceImpl authorServiceImpl;

    /*
    @Test
    @DisplayName("Si ya existe el author creado, debe devlr el return created AuthorDto")
    void create_ShouldReturnCreatedAuthorDto() {
        // Arrange
        AuthorDto authorDto = new AuthorDto(
                "author1",
                "nationality1",
                "BioEs",
                "BioEn",
                1970,
                null,
                "slug1"
        );

        // Mock repository behavior
        when(authorRepository.create(Mockito.any())).thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        AuthorDto createdAuthorDto = authorServiceImpl.create(authorDto);
        // Assert
        assertAll(
                () -> assertNotNull(createdAuthorDto, "Created AuthorDto should not be null"),
                () -> assertEquals(authorDto.name(), createdAuthorDto.name(), "Names should match"),
                () -> assertEquals(authorDto.nationality(), createdAuthorDto.nationality())
        );
    }
    */

    @Test
    @DisplayName("Lanza excepción si el slug ya existe para evitar Autores Duplicados")
    void create_DuplicateSlug_ThrowsException() {
        AuthorDto authorDto = new AuthorDto(
                "author1",
                "nationality1",
                "BioEs",
                "BioEn",
                1970,
                null,
                "slug1"
        );
        // Simula que ya existe un autor con ese slug
        when(authorRepository.existsBySlug("slug1")).thenReturn(true);

        Exception exception = assertThrows(InvalidAuthorException.class, () -> authorServiceImpl.create(authorDto));
        assertEquals("Ya existe un autor con ese slug", exception.getMessage());
    }

    @Test
    @DisplayName("Lanza InvalidAuthorException si el AuthorDto es nulo")
    void create_nullAuthorDto_ShouldThrowInvalidAuthorException() {
        AuthorDto nullDto = null;
        Exception exception = assertThrows(InvalidAuthorException.class, () -> authorServiceImpl.create(nullDto));
        assertEquals("El objeto AuthorDto no puede ser nulo", exception.getMessage());


    }


    @Test
    @DisplayName("Lanza excepción si name es nulo o vacío")
    void create_NullOrEmptyName_ThrowsException() {
        AuthorDto dtoNull = new AuthorDto(null, "nacionalidad", "bioEs", "bioEn", 1970, null, "slug");
        AuthorDto dtoEmpty = new AuthorDto("", "nacionalidad", "bioEs", "bioEn", 1970, null, "slug");
        assertThrows(InvalidAuthorException.class, () -> authorServiceImpl.create(dtoNull));
        assertThrows(InvalidAuthorException.class, () -> authorServiceImpl.create(dtoEmpty));
        // Con assertThrows no es necesario comprobar el mensaje de la excepción aquí.
    }

    @Test
    @DisplayName("Lanza excepción si slug es nulo o vacío")
    void create_NullOrBlankSlug_ThrowsException() {
        AuthorDto dtoNull = new AuthorDto("nombre", "nacionalidad", "bioEs", "bioEn", 1970, null, null);
        AuthorDto dtoBlank = new AuthorDto("nombre", "nacionalidad", "bioEs", "bioEn", 1970, null, "   ");
        assertThrows(InvalidAuthorException.class, () -> authorServiceImpl.create(dtoNull));
        assertThrows(InvalidAuthorException.class, () -> authorServiceImpl.create(dtoBlank));
    }

    // Test create Author with existing slug


    // ....

}