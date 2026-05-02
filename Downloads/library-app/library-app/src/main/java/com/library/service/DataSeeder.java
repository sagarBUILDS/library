package com.library.service;

import com.library.entity.Author;
import com.library.entity.Book;
import com.library.repository.AuthorRepository;
import com.library.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private BookRepository bookRepository;

    @Override
    public void run(String... args) {
        if (authorRepository.count() > 0) return;

        // 10 Authors
        Author a1 = authorRepository.save(new Author("George Orwell", "British", 1903));
        Author a2 = authorRepository.save(new Author("J.K. Rowling", "British", 1965));
        Author a3 = authorRepository.save(new Author("Leo Tolstoy", "Russian", 1828));
        Author a4 = authorRepository.save(new Author("Mark Twain", "American", 1835));
        Author a5 = authorRepository.save(new Author("Fyodor Dostoevsky", "Russian", 1821));
        Author a6 = authorRepository.save(new Author("Jane Austen", "British", 1775));
        Author a7 = authorRepository.save(new Author("Ernest Hemingway", "American", 1899));
        Author a8 = authorRepository.save(new Author("Franz Kafka", "Czech", 1883));
        Author a9 = authorRepository.save(new Author("Gabriel Garcia Marquez", "Colombian", 1927));
        Author a10 = authorRepository.save(new Author("Haruki Murakami", "Japanese", 1949));

        // 10 Books
        bookRepository.save(new Book("1984", "Dystopian", 1949, "978-0451524935", a1));
        bookRepository.save(new Book("Harry Potter and the Sorcerer's Stone", "Fantasy", 1997, "978-0439708180", a2));
        bookRepository.save(new Book("War and Peace", "Historical Fiction", 1869, "978-0140447934", a3));
        bookRepository.save(new Book("The Adventures of Tom Sawyer", "Adventure", 1876, "978-0486400778", a4));
        bookRepository.save(new Book("Crime and Punishment", "Psychological Fiction", 1866, "978-0486415871", a5));
        bookRepository.save(new Book("Pride and Prejudice", "Romance", 1813, "978-0141439518", a6));
        bookRepository.save(new Book("The Old Man and the Sea", "Literary Fiction", 1952, "978-0684801223", a7));
        bookRepository.save(new Book("The Metamorphosis", "Absurdist Fiction", 1915, "978-0553213690", a8));
        bookRepository.save(new Book("One Hundred Years of Solitude", "Magical Realism", 1967, "978-0060883287", a9));
        bookRepository.save(new Book("Norwegian Wood", "Contemporary Fiction", 1987, "978-0375704024", a10));

        System.out.println("✅ Database seeded with 10 authors and 10 books.");
    }
}
