package com.library.repository;

import com.library.entity.Book;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Book repository implementation using in-memory storage.
 * Follows SOLID principles and provides specific book search methods.
 */
public class BookRepository implements Repository<Book> {
    
    private final Map<String, Book> books;
    
    public BookRepository() {
        this.books = new HashMap<>();
    }
    
    @Override
    public boolean save(Book book) {
        if (book == null || book.getId() == null) {
            return false;
        }
        books.put(book.getId(), book);
        return true;
    }
    
    @Override
    public Optional<Book> findById(String id) {
        return Optional.ofNullable(books.get(id));
    }
    
    @Override
    public List<Book> findAll() {
        return books.values().stream().collect(Collectors.toList());
    }
    
    @Override
    public boolean update(Book book) {
        if (book == null || book.getId() == null || !exists(book.getId())) {
            return false;
        }
        books.put(book.getId(), book);
        return true;
    }
    
    @Override
    public boolean delete(String id) {
        return books.remove(id) != null;
    }
    
    @Override
    public boolean exists(String id) {
        return books.containsKey(id);
    }
    
    @Override
    public long count() {
        return books.size();
    }
    
    // Book-specific search methods
    public List<Book> findByTitle(String title) {
        return books.values().stream()
                .filter(book -> book.getTitle() != null && 
                               book.getTitle().toLowerCase().contains(title.toLowerCase()))
                .collect(Collectors.toList());
    }
    
    public List<Book> findByAuthor(String author) {
        return books.values().stream()
                .filter(book -> book.getAuthor() != null && 
                               book.getAuthor().toLowerCase().contains(author.toLowerCase()))
                .collect(Collectors.toList());
    }
    
    public Optional<Book> findByISBN(String isbn) {
        return books.values().stream()
                .filter(book -> book.getIsbn() != null && book.getIsbn().equals(isbn))
                .findFirst();
    }
    
    public List<Book> findByStatus(com.library.entity.BookStatus status) {
        return books.values().stream()
                .filter(book -> book.getStatus() == status)
                .collect(Collectors.toList());
    }
    
    public List<Book> findByBranch(String branchId) {
        return books.values().stream()
                .filter(book -> book.getBranchId() != null && 
                               book.getBranchId().equals(branchId))
                .collect(Collectors.toList());
    }
    
    public List<Book> findAvailableBooks() {
        return findByStatus(com.library.entity.BookStatus.AVAILABLE);
    }
}
