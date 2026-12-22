package org.example.dao;


import org.example.entity.Book;

import java.util.List;

public interface BookDao {
    int insert(Book book);

    int deleteById(Integer id);

    int update(Book book);

    Book selectById(Integer id);

    List<Book> selectAll();
}
