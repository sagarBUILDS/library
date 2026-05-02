package com.library.service;

import com.library.entity.Author;
import com.library.repository.AuthorRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.dao.DataIntegrityViolationException;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AuthorServiceTest {

    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private AuthorService authorService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void getAllAuthors_returnsAll() {
        List<Author> authors = Arrays.asList(
            new Author("Author A", "British", 1900),
            new Author("Author B", "American", 1920)
        );
        when(authorRepository.findAll()).thenReturn(authors);

        List<Author> result = authorService.getAllAuthors();

        assertEquals(2, result.size());
        verify(authorRepository, times(1)).findAll();
    }

    @Test
    void getAuthorById_found() {
        Author author = new Author("George Orwell", "British", 1903);
        author.setId(1L);
        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));

        Optional<Author> result = authorService.getAuthorById(1L);

        assertTrue(result.isPresent());
        assertEquals("George Orwell", result.get().getName());
    }

    @Test
    void getAuthorById_notFound() {
        when(authorRepository.findById(99L)).thenReturn(Optional.empty());
        Optional<Author> result = authorService.getAuthorById(99L);
        assertFalse(result.isPresent());
    }

    @Test
    void saveAuthor_success() {
        Author author = new Author("New Author", "French", 1970);
        when(authorRepository.existsByName("New Author")).thenReturn(false);
        when(authorRepository.save(author)).thenReturn(author);

        Author saved = authorService.saveAuthor(author);

        assertNotNull(saved);
        verify(authorRepository).save(author);
    }

    @Test
    void saveAuthor_duplicateName_throwsException() {
        Author author = new Author("George Orwell", "British", 1903);
        when(authorRepository.existsByName("George Orwell")).thenReturn(true);

        assertThrows(DataIntegrityViolationException.class,
            () -> authorService.saveAuthor(author));

        verify(authorRepository, never()).save(any());
    }

    @Test
    void updateAuthor_success() {
        Author existing = new Author("Old Name", "British", 1900);
        existing.setId(1L);
        Author updated = new Author("New Name", "American", 1910);

        when(authorRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(authorRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        Author result = authorService.updateAuthor(1L, updated);

        assertEquals("New Name", result.getName());
        assertEquals("American", result.getNationality());
    }

    @Test
    void updateAuthor_notFound_throwsException() {
        when(authorRepository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class,
            () -> authorService.updateAuthor(99L, new Author()));
    }
}
