package com.library.repository;

import com.library.entity.Author;
import com.library.entity.Book;
import com.library.entity.BookAuthorDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private AuthorRepository authorRepository;

    private Author author;

    @BeforeEach
    void setUp() {
        author = authorRepository.save(new Author("Test Author", "British", 1900));
    }

    @Test
    void saveAndFindBook() {
        Book book = new Book("Test Book", "Fiction", 2000, "TEST-ISBN", author);
        Book saved = bookRepository.save(book);
        assertNotNull(saved.getId());
    }

    @Test
    void existsByIsbn_true() {
        bookRepository.save(new Book("Book A", "Fiction", 2000, "ISBN-EXISTS", author));
        assertTrue(bookRepository.existsByIsbn("ISBN-EXISTS"));
    }

    @Test
    void existsByIsbn_false() {
        assertFalse(bookRepository.existsByIsbn("NON-EXISTENT-ISBN"));
    }

    @Test
    void findAllBooksWithAuthors_innerJoin() {
        bookRepository.save(new Book("Book 1", "Drama", 2001, "ISBN-A", author));
        bookRepository.save(new Book("Book 2", "Comedy", 2002, "ISBN-B", author));

        List<BookAuthorDTO> dtos = bookRepository.findAllBooksWithAuthors();

        assertEquals(2, dtos.size());
        dtos.forEach(dto -> assertEquals("Test Author", dto.getAuthorName()));
    }

    @Test
    void findByGenre_returnsFiltered() {
        bookRepository.save(new Book("SciFi Book", "Sci-Fi", 2010, "ISBN-SF", author));
        bookRepository.save(new Book("Drama Book", "Drama", 2011, "ISBN-DR", author));

        List<Book> scifi = bookRepository.findByGenre("Sci-Fi");
        assertEquals(1, scifi.size());
        assertEquals("SciFi Book", scifi.get(0).getTitle());
    }
}
