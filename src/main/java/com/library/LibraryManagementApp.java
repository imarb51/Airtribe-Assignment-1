package com.library;

import com.library.entity.*;
import com.library.repository.*;
import com.library.service.*;

/**
 * Main application class demonstrating the Library Management System.
 * This class serves as the entry point and demonstrates the usage of all components.
 */
public class LibraryManagementApp {
    
    public static void main(String[] args) {
        System.out.println("=== Library Management System ===");
        
        // Initialize repositories
        Repository<Book> bookRepository = new BookRepository();
        Repository<Patron> patronRepository = new PatronRepository();
        Repository<Transaction> transactionRepository = new TransactionRepository();
        
        // Initialize service
        LibraryService libraryService = new LibraryService(
            bookRepository, patronRepository, transactionRepository);
        
        // Demonstrate functionality
        demonstrateBookManagement(libraryService);
        demonstratePatronManagement(libraryService);
        demonstrateLendingProcess(libraryService);
        
        System.out.println("\n=== System Demo Complete ===");
    }
    
    private static void demonstrateBookManagement(LibraryService service) {
        System.out.println("\n--- Book Management Demo ---");
        
        // Add books
        Book book1 = new Book("1", "The Great Gatsby", "F. Scott Fitzgerald", "978-0-7432-7356-5", 1925);
        Book book2 = new Book("2", "To Kill a Mockingbird", "Harper Lee", "978-0-06-112008-4", 1960);
        Book book3 = new Book("3", "1984", "George Orwell", "978-0-452-28423-4", 1949);
        
        service.addBook(book1);
        service.addBook(book2);
        service.addBook(book3);
        
        System.out.println("Added " + service.getAllBooks().size() + " books to the library.");
        
        // Display all books
        System.out.println("\nAll books in library:");
        for (Book book : service.getAllBooks()) {
            System.out.println("- " + book.getTitle() + " by " + book.getAuthor() + 
                             " (Status: " + book.getStatus() + ")");
        }
    }
    
    private static void demonstratePatronManagement(LibraryService service) {
        System.out.println("\n--- Patron Management Demo ---");
        
        // Add patrons
        Patron patron1 = new Patron("1", "John Doe", "john.doe@email.com", "555-0123");
        Patron patron2 = new Patron("2", "Jane Smith", "jane.smith@email.com", "555-0456");
        
        service.addPatron(patron1);
        service.addPatron(patron2);
        
        System.out.println("Added " + service.getAllPatrons().size() + " patrons to the system.");
        
        // Display all patrons
        System.out.println("\nAll patrons:");
        for (Patron patron : service.getAllPatrons()) {
            System.out.println("- " + patron.getName() + " (" + patron.getEmail() + ")");
        }
    }
    
    private static void demonstrateLendingProcess(LibraryService service) {
        System.out.println("\n--- Lending Process Demo ---");
        
        // Checkout books
        boolean checkout1 = service.checkoutBook("1", "1"); // John checks out The Great Gatsby
        boolean checkout2 = service.checkoutBook("2", "2"); // Jane checks out To Kill a Mockingbird
        
        System.out.println("John checkout result: " + (checkout1 ? "Success" : "Failed"));
        System.out.println("Jane checkout result: " + (checkout2 ? "Success" : "Failed"));
        
        // Show available books after checkout
        System.out.println("\nAvailable books after checkout:");
        for (Book book : service.getAvailableBooks()) {
            System.out.println("- " + book.getTitle());
        }
        
        // Return a book
        boolean return1 = service.returnBook("1"); // Return The Great Gatsby
        System.out.println("\nReturn result for 'The Great Gatsby': " + (return1 ? "Success" : "Failed"));
        
        // Show available books after return
        System.out.println("\nAvailable books after return:");
        for (Book book : service.getAvailableBooks()) {
            System.out.println("- " + book.getTitle());
        }
        
        // Show patron history
        System.out.println("\nJohn's transaction history:");
        for (Transaction transaction : service.getPatronHistory("1")) {
            System.out.println("- Book ID: " + transaction.getBookId() + 
                             ", Status: " + transaction.getStatus() +
                             ", Checkout: " + transaction.getCheckoutDate());
        }
    }
}
