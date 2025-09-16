package com.library.observer;

/**
 * Email notification observer implementation.
 * Follows SOLID principles - SRP: handles only email notifications
 */
public class EmailObserver implements Observer {
    
    private final String observerName;
    
    public EmailObserver(String observerName) {
        this.observerName = observerName;
    }
    
    @Override
    public void update(LibraryEvent event) {
        // In a real implementation, this would send an actual email
        System.out.println(String.format("[EMAIL-%s] %s", observerName, formatEmailMessage(event)));
    }
    
    private String formatEmailMessage(LibraryEvent event) {
        switch (event.getType()) {
            case BOOK_CHECKED_OUT:
                return String.format("Book checkout notification: %s", event.getMessage());
            case BOOK_RETURNED:
                return String.format("Book return notification: %s", event.getMessage());
            case BOOK_OVERDUE:
                return String.format("URGENT - Overdue book: %s", event.getMessage());
            case PATRON_REGISTERED:
                return String.format("New patron registered: %s", event.getMessage());
            case BOOK_RESERVED:
                return String.format("Book reservation: %s", event.getMessage());
            default:
                return String.format("Library notification: %s", event.getMessage());
        }
    }
}
