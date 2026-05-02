package com.library.repository;

import com.library.entity.Book;
import com.library.entity.BookAuthorDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    List<Book> findByGenre(String genre);

    List<Book> findByAuthorId(Long authorId);

    boolean existsByIsbn(String isbn);

    /**
     * Custom JPQL query performing an inner join between Book and Author.
     * Returns a flat DTO with combined fields from both entities.
     */
    @Query("SELECT new com.library.entity.BookAuthorDTO(" +
           "b.id, b.title, b.genre, b.publishedYear, b.isbn, " +
           "a.id, a.name, a.nationality) " +
           "FROM Book b INNER JOIN b.author a")
    List<BookAuthorDTO> findAllBooksWithAuthors();

    /**
     * Inner join filtered by genre.
     */
    @Query("SELECT new com.library.entity.BookAuthorDTO(" +
           "b.id, b.title, b.genre, b.publishedYear, b.isbn, " +
           "a.id, a.name, a.nationality) " +
           "FROM Book b INNER JOIN b.author a " +
           "WHERE b.genre = :genre")
    List<BookAuthorDTO> findBooksWithAuthorsByGenre(@Param("genre") String genre);
}
