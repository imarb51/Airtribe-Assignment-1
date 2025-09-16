package com.library.repository;

import com.library.entity.Transaction;
import com.library.entity.TransactionStatus;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Transaction repository implementation using in-memory storage.
 * Follows SOLID principles and provides specific transaction search methods.
 */
public class TransactionRepository implements Repository<Transaction> {
    
    private final Map<String, Transaction> transactions;
    
    public TransactionRepository() {
        this.transactions = new HashMap<>();
    }
    
    @Override
    public boolean save(Transaction transaction) {
        if (transaction == null || transaction.getId() == null) {
            return false;
        }
        transactions.put(transaction.getId(), transaction);
        return true;
    }
    
    @Override
    public Optional<Transaction> findById(String id) {
        return Optional.ofNullable(transactions.get(id));
    }
    
    @Override
    public List<Transaction> findAll() {
        return transactions.values().stream().collect(Collectors.toList());
    }
    
    @Override
    public boolean update(Transaction transaction) {
        if (transaction == null || transaction.getId() == null || !exists(transaction.getId())) {
            return false;
        }
        transactions.put(transaction.getId(), transaction);
        return true;
    }
    
    @Override
    public boolean delete(String id) {
        return transactions.remove(id) != null;
    }
    
    @Override
    public boolean exists(String id) {
        return transactions.containsKey(id);
    }
    
    @Override
    public long count() {
        return transactions.size();
    }
    
    // Transaction-specific search methods
    public List<Transaction> findByPatronId(String patronId) {
        return transactions.values().stream()
                .filter(transaction -> transaction.getPatronId() != null && 
                                     transaction.getPatronId().equals(patronId))
                .collect(Collectors.toList());
    }
    
    public List<Transaction> findByBookId(String bookId) {
        return transactions.values().stream()
                .filter(transaction -> transaction.getBookId() != null && 
                                     transaction.getBookId().equals(bookId))
                .collect(Collectors.toList());
    }
    
    public List<Transaction> findByStatus(TransactionStatus status) {
        return transactions.values().stream()
                .filter(transaction -> transaction.getStatus() == status)
                .collect(Collectors.toList());
    }
    
    public List<Transaction> findActiveTransactions() {
        return findByStatus(TransactionStatus.ACTIVE);
    }
    
    public List<Transaction> findOverdueTransactions() {
        return transactions.values().stream()
                .filter(Transaction::isOverdue)
                .collect(Collectors.toList());
    }
    
    public Optional<Transaction> findActiveTransactionByBook(String bookId) {
        return transactions.values().stream()
                .filter(transaction -> transaction.getBookId().equals(bookId) && 
                                     transaction.isActive())
                .findFirst();
    }
    
    public List<Transaction> findTransactionsByDateRange(LocalDate startDate, LocalDate endDate) {
        return transactions.values().stream()
                .filter(transaction -> {
                    LocalDate checkoutDate = transaction.getCheckoutDate();
                    return checkoutDate != null && 
                           !checkoutDate.isBefore(startDate) && 
                           !checkoutDate.isAfter(endDate);
                })
                .collect(Collectors.toList());
    }
}
