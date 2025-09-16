package com.library.entity;

import java.util.Objects;

/**
 * Book entity representing a book in the library system.
 * Follows SOLID principles:
 * - SRP: Manages only book-related data and behavior
 * - OCP: Can be extended without modification
 * - LSP: Can be substituted in any context expecting a Book
 */
public class Book {
    private String id;
    private String title;
    private String author;
    private String isbn;
    private int publicationYear;
    private BookStatus status;
    private String branchId;

    // Default constructor
    public Book() {
        this.status = BookStatus.AVAILABLE;
    }

    // Constructor with essential fields
    public Book(String id, String title, String author, String isbn, int publicationYear) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.publicationYear = publicationYear;
        this.status = BookStatus.AVAILABLE;
        this.branchId = "MAIN"; // Default branch
    }

    // Full constructor
    public Book(String id, String title, String author, String isbn, 
                int publicationYear, BookStatus status, String branchId) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.publicationYear = publicationYear;
        this.status = status != null ? status : BookStatus.AVAILABLE;
        this.branchId = branchId != null ? branchId : "MAIN";
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }

    public BookStatus getStatus() {
        return status;
    }

    public void setStatus(BookStatus status) {
        this.status = status;
    }

    public String getBranchId() {
        return branchId;
    }

    public void setBranchId(String branchId) {
        this.branchId = branchId;
    }

    // Business methods
    public boolean isAvailable() {
        return status == BookStatus.AVAILABLE;
    }

    public boolean isCheckedOut() {
        return status == BookStatus.CHECKED_OUT;
    }

    public void checkOut() {
        if (isAvailable()) {
            this.status = BookStatus.CHECKED_OUT;
        } else {
            throw new IllegalStateException("Book is not available for checkout");
        }
    }

    public void returnBook() {
        if (isCheckedOut()) {
            this.status = BookStatus.AVAILABLE;
        } else {
            throw new IllegalStateException("Book is not checked out");
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return Objects.equals(id, book.id) && Objects.equals(isbn, book.isbn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, isbn);
    }

    @Override
    public String toString() {
        return String.format("Book{id='%s', title='%s', author='%s', isbn='%s', " +
                           "year=%d, status=%s, branch='%s'}", 
                           id, title, author, isbn, publicationYear, status, branchId);
    }
}
