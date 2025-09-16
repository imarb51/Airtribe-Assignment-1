package com.library.entity;

/**
 * Enum representing the status of a transaction in the library system.
 * Follows SOLID principles by having a single responsibility.
 */
public enum TransactionStatus {
    ACTIVE("Transaction is currently active"),
    COMPLETED("Transaction has been completed"),
    OVERDUE("Transaction is overdue");

    private final String description;

    TransactionStatus(String description) {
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
