package com.example.demo.controller;

import com.example.demo.model.Book;
import com.example.demo.repository.BookRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class BookController {

    @Autowired
    private BookRepository repo;

    @PostMapping("/book")
    public Book addBook(@RequestBody Book book) {

        return repo.save(book);
    }

    @GetMapping("/books")
    public List<Book> getBooks() {

        return repo.findAll();
    }

    @DeleteMapping("/book/{id}")
    public String deleteBook(@PathVariable int id) {

        repo.deleteById(id);

        return "Book Deleted";
    }

    @PutMapping("/book/{id}")
    public Book updateBook(@PathVariable int id,
                           @RequestBody Book updatedBook) {

        Book book = repo.findById(id).orElse(null);

        if(book != null) {

            book.setBookName(updatedBook.getBookName());
            book.setAuthor(updatedBook.getAuthor());
            book.setGenre(updatedBook.getGenre());
            book.setPrice(updatedBook.getPrice());

            return repo.save(book);
        }

        return null;
    }
}