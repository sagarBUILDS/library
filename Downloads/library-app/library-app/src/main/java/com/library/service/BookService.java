package com.library.service;

import com.library.entity.Book;
import com.library.entity.BookAuthorDTO;
import com.library.repository.AuthorRepository;
import com.library.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    @Autowired
    public BookService(BookRepository bookRepository, AuthorRepository authorRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Optional<Book> getBookById(Long id) {
        return bookRepository.findById(id);
    }

    public Book saveBook(Book book) {
        if (book.getId() == null && bookRepository.existsByIsbn(book.getIsbn())) {
            throw new DataIntegrityViolationException(
                "Book with ISBN '" + book.getIsbn() + "' already exists.");
        }
        return bookRepository.save(book);
    }

    public Book updateBook(Long id, Book updated) {
        Book existing = bookRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Book not found with id: " + id));
        existing.setTitle(updated.getTitle());
        existing.setGenre(updated.getGenre());
        existing.setPublishedYear(updated.getPublishedYear());
        existing.setIsbn(updated.getIsbn());
        if (updated.getAuthor() != null && updated.getAuthor().getId() != null) {
            authorRepository.findById(updated.getAuthor().getId())
                .ifPresent(existing::setAuthor);
        }
        return bookRepository.save(existing);
    }

    /** Calls the inner-join custom query in the repository */
    public List<BookAuthorDTO> getBooksWithAuthors() {
        return bookRepository.findAllBooksWithAuthors();
    }

    public List<Book> getBooksByGenre(String genre) {
        return bookRepository.findByGenre(genre);
    }
}
