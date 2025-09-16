package com.library.entity;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Patron entity representing a library member.
 * Follows SOLID principles:
 * - SRP: Manages only patron-related data and behavior
 * - OCP: Can be extended without modification
 * - LSP: Can be substituted in any context expecting a Patron
 */
public class Patron {
    private String id;
    private String name;
    private String email;
    private String phone;
    private String address;
    private LocalDate joinDate;
    private List<String> borrowHistory; // List of transaction IDs

    // Default constructor
    public Patron() {
        this.joinDate = LocalDate.now();
        this.borrowHistory = new ArrayList<>();
    }

    // Constructor with essential fields
    public Patron(String id, String name, String email, String phone) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.joinDate = LocalDate.now();
        this.borrowHistory = new ArrayList<>();
    }

    // Full constructor
    public Patron(String id, String name, String email, String phone, 
                  String address, LocalDate joinDate) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.joinDate = joinDate != null ? joinDate : LocalDate.now();
        this.borrowHistory = new ArrayList<>();
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public LocalDate getJoinDate() {
        return joinDate;
    }

    public void setJoinDate(LocalDate joinDate) {
        this.joinDate = joinDate;
    }

    public List<String> getBorrowHistory() {
        return new ArrayList<>(borrowHistory); // Return defensive copy
    }

    public void setBorrowHistory(List<String> borrowHistory) {
        this.borrowHistory = borrowHistory != null ? new ArrayList<>(borrowHistory) : new ArrayList<>();
    }

    // Business methods
    public void addToBorrowHistory(String transactionId) {
        if (transactionId != null && !transactionId.trim().isEmpty()) {
            this.borrowHistory.add(transactionId);
        }
    }

    public int getBorrowCount() {
        return borrowHistory.size();
    }

    public boolean hasActiveBorrows() {
        // This would typically check with the transaction service
        // For now, we'll return false as a placeholder
        return false;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Patron patron = (Patron) o;
        return Objects.equals(id, patron.id) && Objects.equals(email, patron.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, email);
    }

    @Override
    public String toString() {
        return String.format("Patron{id='%s', name='%s', email='%s', phone='%s', " +
                           "address='%s', joinDate=%s, borrowCount=%d}", 
                           id, name, email, phone, address, joinDate, borrowHistory.size());
    }
}
