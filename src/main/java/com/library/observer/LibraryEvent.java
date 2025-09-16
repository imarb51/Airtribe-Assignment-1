package com.library.observer;

import java.time.LocalDateTime;

/**
 * Event class representing various library events.
 * Follows SOLID principles - SRP: manages event data only
 */
public class LibraryEvent {
    
    public enum EventType {
        BOOK_CHECKED_OUT,
        BOOK_RETURNED,
        BOOK_OVERDUE,
        PATRON_REGISTERED,
        BOOK_RESERVED
    }
    
    private final EventType type;
    private final String message;
    private final String bookId;
    private final String patronId;
    private final LocalDateTime timestamp;
    
    public LibraryEvent(EventType type, String message) {
        this(type, message, null, null);
    }
    
    public LibraryEvent(EventType type, String message, String bookId, String patronId) {
        this.type = type;
        this.message = message;
        this.bookId = bookId;
        this.patronId = patronId;
        this.timestamp = LocalDateTime.now();
    }
    
    // Getters
    public EventType getType() {
        return type;
    }
    
    public String getMessage() {
        return message;
    }
    
    public String getBookId() {
        return bookId;
    }
    
    public String getPatronId() {
        return patronId;
    }
    
    public LocalDateTime getTimestamp() {
        return timestamp;
    }
    
    @Override
    public String toString() {
        return String.format("[%s] %s - %s (Book: %s, Patron: %s)", 
                           timestamp, type, message, bookId, patronId);
    }
}
