package com.sunyichun.model;

import java.time.LocalDate;

/**
 * 图书实体类。
 * 保存图书编号、书名、作者、出版社、分类、库存与借阅状态等信息。
 */
public class Book {
    private String isbn;
    private String title;
    private String author;
    private String publisher;
    private String category;
    private int totalStock;
    private int availableStock;
    private LocalDate publishDate;
    private boolean borrowed;

    public Book(String isbn, String title, String author, String publisher,
                String category, int totalStock, LocalDate publishDate) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.publisher = publisher;
        this.category = category;
        this.totalStock = totalStock;
        this.availableStock = totalStock;
        this.publishDate = publishDate;
        this.borrowed = false;
    }

    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getPublisher() { return publisher; }
    public String getCategory() { return category; }
    public int getTotalStock() { return totalStock; }
    public int getAvailableStock() { return availableStock; }
    public LocalDate getPublishDate() { return publishDate; }
    public boolean isBorrowed() { return borrowed; }

    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setPublisher(String publisher) { this.publisher = publisher; }
    public void setCategory(String category) { this.category = category; }
    public void setPublishDate(LocalDate publishDate) { this.publishDate = publishDate; }

    public boolean borrowOne() {
        if (availableStock <= 0) {
            return false;
        }
        availableStock--;
        borrowed = availableStock == 0;
        return true;
    }

    public boolean returnOne() {
        if (availableStock >= totalStock) {
            return false;
        }
        availableStock++;
        borrowed = availableStock == 0;
        return true;
    }

    @Override
    public String toString() {
        return String.format("%s | %s | %s | 库存 %d/%d",
                isbn, title, author, availableStock, totalStock);
    }
}
