package com.library.entity;

/**
 * Enum representing the status of a book in the library system.
 * Follows SOLID principles by having a single responsibility.
 */
public enum BookStatus {
    AVAILABLE("Book is available for checkout"),
    CHECKED_OUT("Book is currently checked out"),
    RESERVED("Book is reserved for a patron"),
    MAINTENANCE("Book is under maintenance or repair");

    private final String description;

    BookStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return name() + ": " + description;
    }
}
