package com.library.service;

import com.library.entity.Author;
import com.library.entity.Book;
import com.library.entity.BookAuthorDTO;
import com.library.repository.AuthorRepository;
import com.library.repository.BookRepository;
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

class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private BookService bookService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void getAllBooks_returnsAll() {
        Author author = new Author("Orwell", "British", 1903);
        List<Book> books = Arrays.asList(
            new Book("1984", "Dystopian", 1949, "ISBN-001", author),
            new Book("Animal Farm", "Satire", 1945, "ISBN-002", author)
        );
        when(bookRepository.findAll()).thenReturn(books);

        List<Book> result = bookService.getAllBooks();

        assertEquals(2, result.size());
    }

    @Test
    void saveBook_duplicateIsbn_throwsException() {
        Book book = new Book("Test", "Fiction", 2000, "DUPLICATE-ISBN", null);
        when(bookRepository.existsByIsbn("DUPLICATE-ISBN")).thenReturn(true);

        assertThrows(DataIntegrityViolationException.class,
            () -> bookService.saveBook(book));

        verify(bookRepository, never()).save(any());
    }

    @Test
    void saveBook_success() {
        Author author = new Author("Orwell", "British", 1903);
        Book book = new Book("1984", "Dystopian", 1949, "NEW-ISBN", author);
        when(bookRepository.existsByIsbn("NEW-ISBN")).thenReturn(false);
        when(bookRepository.save(book)).thenReturn(book);

        Book saved = bookService.saveBook(book);

        assertNotNull(saved);
        assertEquals("1984", saved.getTitle());
    }

    @Test
    void getBooksWithAuthors_callsInnerJoin() {
        List<BookAuthorDTO> dtos = Arrays.asList(
            new BookAuthorDTO(1L, "1984", "Dystopian", 1949, "ISBN-001",
                              1L, "George Orwell", "British")
        );
        when(bookRepository.findAllBooksWithAuthors()).thenReturn(dtos);

        List<BookAuthorDTO> result = bookService.getBooksWithAuthors();

        assertEquals(1, result.size());
        assertEquals("George Orwell", result.get(0).getAuthorName());
        verify(bookRepository).findAllBooksWithAuthors();
    }

    @Test
    void updateBook_notFound_throwsException() {
        when(bookRepository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class,
            () -> bookService.updateBook(99L, new Book()));
    }

    @Test
    void getBookById_found() {
        Author author = new Author("Orwell", "British", 1903);
        Book book = new Book("1984", "Dystopian", 1949, "ISBN-001", author);
        book.setId(1L);
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));

        Optional<Book> result = bookService.getBookById(1L);

        assertTrue(result.isPresent());
        assertEquals("1984", result.get().getTitle());
    }
}
