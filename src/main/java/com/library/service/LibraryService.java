package com.library.service;

import com.library.entity.*;
import com.library.repository.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Main library service implementing core business logic.
 * Follows SOLID principles:
 * - SRP: Handles library operations
 * - OCP: Open for extension
 * - DIP: Depends on abstractions (Repository interfaces)
 */
public class LibraryService {
    
    private final Repository<Book> bookRepository;
    private final Repository<Patron> patronRepository;
    private final Repository<Transaction> transactionRepository;
    
    public LibraryService(Repository<Book> bookRepository,
                         Repository<Patron> patronRepository,
                         Repository<Transaction> transactionRepository) {
        this.bookRepository = bookRepository;
        this.patronRepository = patronRepository;
        this.transactionRepository = transactionRepository;
    }
    
    // Book Management
    public boolean addBook(Book book) {
        if (book == null) {
            return false;
        }
        if (book.getId() == null) {
            book.setId(UUID.randomUUID().toString());
        }
        return bookRepository.save(book);
    }
    
    public boolean removeBook(String bookId) {
        Optional<Book> book = bookRepository.findById(bookId);
        if (book.isPresent() && book.get().isAvailable()) {
            return bookRepository.delete(bookId);
        }
        return false;
    }
    
    public boolean updateBook(Book book) {
        return bookRepository.update(book);
    }
    
    public Optional<Book> getBook(String bookId) {
        return bookRepository.findById(bookId);
    }
    
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }
    
    // Patron Management
    public boolean addPatron(Patron patron) {
        if (patron == null) {
            return false;
        }
        if (patron.getId() == null) {
            patron.setId(UUID.randomUUID().toString());
        }
        return patronRepository.save(patron);
    }
    
    public boolean updatePatron(Patron patron) {
        return patronRepository.update(patron);
    }
    
    public Optional<Patron> getPatron(String patronId) {
        return patronRepository.findById(patronId);
    }
    
    public List<Patron> getAllPatrons() {
        return patronRepository.findAll();
    }
    
    // Transaction Management - Checkout
    public boolean checkoutBook(String bookId, String patronId) {
        Optional<Book> bookOpt = bookRepository.findById(bookId);
        Optional<Patron> patronOpt = patronRepository.findById(patronId);
        
        if (!bookOpt.isPresent() || !patronOpt.isPresent()) {
            return false;
        }
        
        Book book = bookOpt.get();
        Patron patron = patronOpt.get();
        
        if (!book.isAvailable()) {
            return false;
        }
        
        // Create transaction
        Transaction transaction = new Transaction(
            UUID.randomUUID().toString(),
            bookId,
            patronId
        );
        
        // Update book status
        book.checkOut();
        
        // Update patron history
        patron.addToBorrowHistory(transaction.getId());
        
        // Save changes
        boolean success = transactionRepository.save(transaction) &&
                         bookRepository.update(book) &&
                         patronRepository.update(patron);
        
        return success;
    }
    
    // Transaction Management - Return
    public boolean returnBook(String bookId) {
        Optional<Book> bookOpt = bookRepository.findById(bookId);
        if (!bookOpt.isPresent()) {
            return false;
        }
        
        Book book = bookOpt.get();
        if (!book.isCheckedOut()) {
            return false;
        }
        
        // Find active transaction for this book
        List<Transaction> transactions = transactionRepository.findAll();
        Optional<Transaction> activeTransaction = transactions.stream()
            .filter(t -> t.getBookId().equals(bookId) && t.isActive())
            .findFirst();
        
        if (!activeTransaction.isPresent()) {
            return false;
        }
        
        Transaction transaction = activeTransaction.get();
        
        // Complete transaction
        transaction.completeTransaction();
        
        // Return book
        book.returnBook();
        
        // Save changes
        return transactionRepository.update(transaction) &&
               bookRepository.update(book);
    }
    
    // Reporting and History
    public List<Transaction> getPatronHistory(String patronId) {
        return transactionRepository.findAll().stream()
            .filter(t -> t.getPatronId().equals(patronId))
            .collect(java.util.stream.Collectors.toList());
    }
    
    public List<Transaction> getOverdueTransactions() {
        return transactionRepository.findAll().stream()
            .filter(Transaction::isOverdue)
            .collect(java.util.stream.Collectors.toList());
    }
    
    public List<Book> getAvailableBooks() {
        return bookRepository.findAll().stream()
            .filter(Book::isAvailable)
            .collect(java.util.stream.Collectors.toList());
    }
}
