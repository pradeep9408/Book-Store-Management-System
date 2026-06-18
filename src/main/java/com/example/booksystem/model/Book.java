package com.example.booksystem.model;

public class Book {

    private int id;
    private String bookName;
    private String authorName;
    private String category;
    private String publisher;
    private double price;
    private int quantity;
    private int publishedYear;
    private String isbn;
    private String language;

    public Book(int id, String bookName, String authorName, String category, String publisher, double price, int quantity, int publishedYear, String isbn, String language) {
        this.id = id;
        this.bookName = bookName;
        this.authorName = authorName;
        this.category = category;
        this.publisher = publisher;
        this.price = price;
        this.quantity = quantity;
        this.publishedYear = publishedYear;
        this.isbn = isbn;
        this.language = language;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public String getAuthorName() {
        return authorName;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getPublishedYear() {
        return publishedYear;
    }

    public void setPublishedYear(int publishedYear) {
        this.publishedYear = publishedYear;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }
}
