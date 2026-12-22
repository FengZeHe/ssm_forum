package org.example.service;

import org.example.entity.Book;

import java.util.List;

public interface BookService {
    void save(Book book);

    void delete(Integer id);

    void update(Book book);

    Book getById(Integer id);

    List<Book> listAll();
}


