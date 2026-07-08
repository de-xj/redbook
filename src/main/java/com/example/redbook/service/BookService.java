package com.example.redbook.service;

import com.example.redbook.entity.Book;
import com.example.redbook.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    // 无分页（用于获取全量分类列表）
    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    public Book findById(Long id) {
        return bookRepository.findById(id).orElse(null);
    }

    public List<Book> search(String keyword) {
        return bookRepository.searchByKeyword(keyword);
    }

    public List<Book> findByCategory(String category) {
        return bookRepository.findByCategoryContaining(category);
    }

    // 分页方法
    public Page<Book> findAll(Pageable pageable) {
        return bookRepository.findAll(pageable);
    }

    public Page<Book> search(String keyword, Pageable pageable) {
        return bookRepository.searchByKeyword(keyword, pageable);
    }

    public Page<Book> findByCategory(String category, Pageable pageable) {
        return bookRepository.findByCategoryContaining(category, pageable);
    }

    // 增删改
    public Book save(Book book) {
        return bookRepository.save(book);
    }

    public void delete(Long id) {
        bookRepository.deleteById(id);
    }

    public void deleteAll() {
        bookRepository.deleteAll();
    }
}