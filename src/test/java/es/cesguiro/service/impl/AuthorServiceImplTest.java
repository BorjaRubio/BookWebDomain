package es.cesguiro.service.impl;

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

    // Test create Author with null AuthorDto

    @Test
    @DisplayName("Si le pasamos un AuthorDto Nulo debe devolvernos la excepcion personalizada  Aut devolvernos nulo") // Crear una excepcion aposta para este caso
    void nullAuthorDto_ShouldReturnNullAuthor() {
        // Arrange
        AuthorDto authorDto = null;

        // Mock repository behavior

        // Act
        AuthorDto createdAuthorDto = authorServiceImpl.create(authorDto);

        // Assert
        assertNull(createdAuthorDto, "Created AuthorDto should be null");
    }

    // Test create Author with existing slug

    @Test
    @DisplayName("Si le pasamos un AuthorDto con slug existente")

    // ....

}