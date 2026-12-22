package org.example.web;

import org.example.entity.Book;
import org.example.service.BookService;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Configuration
@RequestMapping("/api/book")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public List<Book> listAll() {
        return bookService.listAll();
    }

    @GetMapping("/{id}")
    public Book getById(@PathVariable Integer id) {
        return bookService.getById(id);
    }

    @PostMapping
    public Book save(@RequestBody Book book) {
        bookService.save(book);
        return book;
    }

    @PutMapping("/{id}")
    public Book update(@PathVariable Integer id, @RequestBody Book book) {
        book.setId(id);
        bookService.update(book);
        return book;
    }

    @DeleteMapping("/{id}")
    public Integer deleteById(@PathVariable Integer id) {
        bookService.delete(id);
        return id;
    }

}
