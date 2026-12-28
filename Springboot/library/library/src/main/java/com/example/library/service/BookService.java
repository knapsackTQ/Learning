package com.example.library.service;

import com.example.library.dto.BookRequest;
import com.example.library.entity.Book;
import com.example.library.repository.BookRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class BookService {

    private final BookRepository repository;

    public BookService(BookRepository repository) {
        this.repository = repository;
    }

    public List<Book> getAll() {
        return repository.findAll();
    }

    public Book getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found with id: " + id));
    }

    public Book create(BookRequest request) {
        if (repository.existsByIsbn(request.isbn().trim())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "A book with this ISBN already exists");
        }
        Book book = new Book(
                request.title().trim(),
                request.author().trim(),
                request.isbn().trim(),
                request.availableCopies()
        );
        return repository.save(book);
    }

    public Book update(Long id, BookRequest request) {
        Book existing = getById(id);
        existing.setTitle(request.title().trim());
        existing.setAuthor(request.author().trim());
        existing.setIsbn(request.isbn().trim());
        existing.setAvailableCopies(request.availableCopies());
        return repository.save(existing);
    }

    public void delete(Long id) {
        Book existing = getById(id);
        repository.delete(existing);
    }
}
