package com.sunyichun.dao;

import com.sunyichun.model.Book;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * 图书数据访问对象。
 * 本项目使用内存集合保存数据；若后续接入数据库，可在本类替换为 JDBC 实现。
 */
public class BookDao {
    private final List<Book> books = new ArrayList<>();

    public void add(Book book) {
        books.add(book);
    }

    public boolean update(Book book) {
        Optional<Book> existing = findByIsbn(book.getIsbn());
        if (!existing.isPresent()) {
            return false;
        }
        Book target = existing.get();
        target.setTitle(book.getTitle());
        target.setAuthor(book.getAuthor());
        target.setPublisher(book.getPublisher());
        target.setCategory(book.getCategory());
        target.setPublishDate(book.getPublishDate());
        return true;
    }

    public boolean delete(String isbn) {
        return books.removeIf(book -> book.getIsbn().equals(isbn));
    }

    public Optional<Book> findByIsbn(String isbn) {
        return books.stream()
                .filter(book -> book.getIsbn().equals(isbn))
                .findFirst();
    }

    public List<Book> searchByKeyword(String keyword) {
        String lowerKeyword = keyword.toLowerCase();
        return books.stream()
                .filter(book -> book.getTitle().toLowerCase().contains(lowerKeyword)
                        || book.getAuthor().toLowerCase().contains(lowerKeyword)
                        || book.getIsbn().toLowerCase().contains(lowerKeyword))
                .collect(Collectors.toList());
    }

    public List<Book> findAll() {
        return new ArrayList<>(books);
    }
}
