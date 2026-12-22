package org.example.service.impl;

import org.example.dao.BookDao;
import org.example.entity.Book;
import org.example.service.BookService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BookServiceImpl implements BookService {
    private final BookDao bookDao;

    public BookServiceImpl(BookDao bookDao) {
        this.bookDao = bookDao;
    }

    @Override
    @Transactional
    public void save(Book book) {
        bookDao.insert(book);
        Book saved = bookDao.selectById(book.getId());
        book.setCreatedAt(saved.getCreatedAt());
        book.setUpdatedAt(saved.getUpdatedAt());
    }

    @Override
    @Transactional
    public void delete(Integer id) {
        bookDao.deleteById(id);
    }

    @Override
    @Transactional
    public void update(Book book) {
        bookDao.update(book);
    }

    @Override
    public Book getById(Integer id) {
        return bookDao.selectById(id);
    }

    @Override
    public List<Book> listAll() {
        return bookDao.selectAll();
    }
}
