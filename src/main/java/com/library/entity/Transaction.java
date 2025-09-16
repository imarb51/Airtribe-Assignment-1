package com.library.entity;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Transaction entity representing a book lending transaction.
 * Follows SOLID principles:
 * - SRP: Manages only transaction-related data and behavior
 * - OCP: Can be extended without modification
 * - LSP: Can be substituted in any context expecting a Transaction
 */
public class Transaction {
    private String id;
    private String bookId;
    private String patronId;
    private LocalDate checkoutDate;
    private LocalDate returnDate;
    private LocalDate dueDate;
    private TransactionStatus status;

    // Default constructor
    public Transaction() {
        this.checkoutDate = LocalDate.now();
        this.dueDate = LocalDate.now().plusDays(14); // Default 2 weeks
        this.status = TransactionStatus.ACTIVE;
    }

    // Constructor for new checkout
    public Transaction(String id, String bookId, String patronId) {
        this.id = id;
        this.bookId = bookId;
        this.patronId = patronId;
        this.checkoutDate = LocalDate.now();
        this.dueDate = LocalDate.now().plusDays(14); // Default 2 weeks
        this.status = TransactionStatus.ACTIVE;
    }

    // Full constructor
    public Transaction(String id, String bookId, String patronId, 
                      LocalDate checkoutDate, LocalDate returnDate, 
                      LocalDate dueDate, TransactionStatus status) {
        this.id = id;
        this.bookId = bookId;
        this.patronId = patronId;
        this.checkoutDate = checkoutDate != null ? checkoutDate : LocalDate.now();
        this.returnDate = returnDate;
        this.dueDate = dueDate != null ? dueDate : LocalDate.now().plusDays(14);
        this.status = status != null ? status : TransactionStatus.ACTIVE;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getBookId() {
        return bookId;
    }

    public void setBookId(String bookId) {
        this.bookId = bookId;
    }

    public String getPatronId() {
        return patronId;
    }

    public void setPatronId(String patronId) {
        this.patronId = patronId;
    }

    public LocalDate getCheckoutDate() {
        return checkoutDate;
    }

    public void setCheckoutDate(LocalDate checkoutDate) {
        this.checkoutDate = checkoutDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public TransactionStatus getStatus() {
        return status;
    }

    public void setStatus(TransactionStatus status) {
        this.status = status;
    }

    // Business methods
    public boolean isActive() {
        return status == TransactionStatus.ACTIVE;
    }

    public boolean isOverdue() {
        return status == TransactionStatus.OVERDUE || 
               (isActive() && LocalDate.now().isAfter(dueDate));
    }

    public boolean isCompleted() {
        return status == TransactionStatus.COMPLETED;
    }

    public void completeTransaction() {
        if (isActive()) {
            this.returnDate = LocalDate.now();
            this.status = TransactionStatus.COMPLETED;
        } else {
            throw new IllegalStateException("Transaction is not active");
        }
    }

    public void markOverdue() {
        if (isActive() && LocalDate.now().isAfter(dueDate)) {
            this.status = TransactionStatus.OVERDUE;
        }
    }

    public long getDaysOverdue() {
        if (isOverdue() && returnDate == null) {
            return LocalDate.now().toEpochDay() - dueDate.toEpochDay();
        }
        return 0;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Transaction that = (Transaction) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("Transaction{id='%s', bookId='%s', patronId='%s', " +
                           "checkoutDate=%s, returnDate=%s, dueDate=%s, status=%s}", 
                           id, bookId, patronId, checkoutDate, returnDate, dueDate, status);
    }
}
