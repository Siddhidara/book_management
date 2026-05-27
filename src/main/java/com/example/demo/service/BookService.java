package com.example.demo.service;

import com.example.demo.model.Book;
import com.example.demo.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    @Autowired
    private BookRepository repo;

    // Add Book
    public Book addBook(Book book) {
        return repo.save(book);
    }

    // Get All Books
    public List<Book> getAllBooks() {
        return repo.findAll();
    }

    // Get Book By ID
    public Optional<Book> getBookById(int id) {
        return repo.findById(id);
    }

    // Update Book
    public Book updateBook(Book book) {
        return repo.save(book);
    }

    // Delete Book
    public String deleteBook(int id) {

        repo.deleteById(id);

        return "Book Deleted Successfully";
    }
}