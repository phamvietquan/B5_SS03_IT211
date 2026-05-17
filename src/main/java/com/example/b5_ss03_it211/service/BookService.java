package com.example.b5_ss03_it211.service;

import com.example.b5_ss03_it211.model.dto.BookRequest;
import com.example.b5_ss03_it211.model.entity.Book;
import com.example.b5_ss03_it211.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Optional<Book> getBookById(int id) {
        return bookRepository.findById(id);
    }

    public List<Book> getBooksByAuthor(String author) {
        return bookRepository.findByAuthor(author);
    }

    public Book createBook(BookRequest req) {
        Book book = new Book();
        book.setTitle(req.getTitle());
        book.setAuthor(req.getAuthor());
        book.setYear(req.getYear());
        book.setAvailable(req.getAvailable());
        return bookRepository.save(book);
    }

    public Optional<Book> updateBook(int id, BookRequest req) {
        Book updated = new Book();
        updated.setTitle(req.getTitle());
        updated.setAuthor(req.getAuthor());
        updated.setYear(req.getYear());
        updated.setAvailable(req.getAvailable());
        return bookRepository.update(id, updated);
    }

    public boolean deleteBook(int id) {
        return bookRepository.deleteById(id);
    }
}
