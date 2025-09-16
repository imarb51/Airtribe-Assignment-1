package com.library.service;

import com.library.entity.*;
import com.library.repository.*;
import com.library.observer.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Enhanced library service with Observer pattern implementation.
 * Follows SOLID principles and implements Observable for event notifications.
 */
public class EnhancedLibraryService implements Observable {
    
    private final Repository<Book> bookRepository;
    private final Repository<Patron> patronRepository;
    private final Repository<Transaction> transactionRepository;
    private final List<Observer> observers;
    
    public EnhancedLibraryService(Repository<Book> bookRepository,
                                 Repository<Patron> patronRepository,
                                 Repository<Transaction> transactionRepository) {
        this.bookRepository = bookRepository;
        this.patronRepository = patronRepository;
        this.transactionRepository = transactionRepository;
        this.observers = new ArrayList<>();
    }
    
    // Observable implementation
    @Override
    public void addObserver(Observer observer) {
        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
        }
    }
    
    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }
    
    @Override
    public void notifyObservers(LibraryEvent event) {
        for (Observer observer : observers) {
            observer.update(event);
        }
    }
    
    // Book Management with Events
    public boolean addBook(Book book) {
        if (book == null) {
            return false;
        }
        if (book.getId() == null) {
            book.setId(UUID.randomUUID().toString());
        }
        
        boolean success = bookRepository.save(book);
        if (success) {
            LibraryEvent event = new LibraryEvent(
                LibraryEvent.EventType.BOOK_CHECKED_OUT,
                String.format("New book added: %s by %s", book.getTitle(), book.getAuthor()),
                book.getId(),
                null
            );
            notifyObservers(event);
        }
        return success;
    }
    
    public boolean removeBook(String bookId) {
        Optional<Book> book = bookRepository.findById(bookId);
        if (book.isPresent() && book.get().isAvailable()) {
            boolean success = bookRepository.delete(bookId);
            if (success) {
                LibraryEvent event = new LibraryEvent(
                    LibraryEvent.EventType.BOOK_CHECKED_OUT,
                    String.format("Book removed: %s", book.get().getTitle()),
                    bookId,
                    null
                );
                notifyObservers(event);
            }
            return success;
        }
        return false;
    }
    
    // Patron Management with Events
    public boolean addPatron(Patron patron) {
        if (patron == null) {
            return false;
        }
        if (patron.getId() == null) {
            patron.setId(UUID.randomUUID().toString());
        }
        
        boolean success = patronRepository.save(patron);
        if (success) {
            LibraryEvent event = new LibraryEvent(
                LibraryEvent.EventType.PATRON_REGISTERED,
                String.format("New patron registered: %s", patron.getName()),
                null,
                patron.getId()
            );
            notifyObservers(event);
        }
        return success;
    }
    
    // Enhanced Checkout with Events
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
        
        if (success) {
            LibraryEvent event = new LibraryEvent(
                LibraryEvent.EventType.BOOK_CHECKED_OUT,
                String.format("Book '%s' checked out to %s", book.getTitle(), patron.getName()),
                bookId,
                patronId
            );
            notifyObservers(event);
        }
        
        return success;
    }
    
    // Enhanced Return with Events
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
        Optional<Patron> patronOpt = patronRepository.findById(transaction.getPatronId());
        
        // Complete transaction
        transaction.completeTransaction();
        
        // Return book
        book.returnBook();
        
        // Save changes
        boolean success = transactionRepository.update(transaction) &&
                         bookRepository.update(book);
        
        if (success) {
            String patronName = patronOpt.isPresent() ? patronOpt.get().getName() : "Unknown";
            LibraryEvent event = new LibraryEvent(
                LibraryEvent.EventType.BOOK_RETURNED,
                String.format("Book '%s' returned by %s", book.getTitle(), patronName),
                bookId,
                transaction.getPatronId()
            );
            notifyObservers(event);
        }
        
        return success;
    }
    
    // Overdue book checking with events
    public void checkOverdueBooks() {
        List<Transaction> overdueTransactions = transactionRepository.findAll().stream()
            .filter(Transaction::isOverdue)
            .collect(java.util.stream.Collectors.toList());
        
        for (Transaction transaction : overdueTransactions) {
            if (transaction.getStatus() != TransactionStatus.OVERDUE) {
                transaction.markOverdue();
                transactionRepository.update(transaction);
                
                Optional<Book> bookOpt = bookRepository.findById(transaction.getBookId());
                Optional<Patron> patronOpt = patronRepository.findById(transaction.getPatronId());
                
                String bookTitle = bookOpt.isPresent() ? bookOpt.get().getTitle() : "Unknown";
                String patronName = patronOpt.isPresent() ? patronOpt.get().getName() : "Unknown";
                
                LibraryEvent event = new LibraryEvent(
                    LibraryEvent.EventType.BOOK_OVERDUE,
                    String.format("Book '%s' is overdue - borrowed by %s (%d days overdue)", 
                                bookTitle, patronName, transaction.getDaysOverdue()),
                    transaction.getBookId(),
                    transaction.getPatronId()
                );
                notifyObservers(event);
            }
        }
    }
    
    // Standard service methods
    public Optional<Book> getBook(String bookId) {
        return bookRepository.findById(bookId);
    }
    
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }
    
    public Optional<Patron> getPatron(String patronId) {
        return patronRepository.findById(patronId);
    }
    
    public List<Patron> getAllPatrons() {
        return patronRepository.findAll();
    }
    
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
