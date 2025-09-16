package com.library;

import com.library.entity.*;
import com.library.repository.*;
import com.library.service.*;
import com.library.observer.*;
import com.library.strategy.*;

/**
 * Enhanced main application demonstrating all features including design patterns.
 */
public class EnhancedLibraryApp {
    
    public static void main(String[] args) {
        System.out.println("=== Enhanced Library Management System ===");
        System.out.println("Demonstrating SOLID principles and Design Patterns\n");
        
        // Initialize repositories
        Repository<Book> bookRepository = new BookRepository();
        Repository<Patron> patronRepository = new PatronRepository();
        Repository<Transaction> transactionRepository = new TransactionRepository();
        
        // Initialize enhanced service with Observer pattern
        EnhancedLibraryService libraryService = new EnhancedLibraryService(
            bookRepository, patronRepository, transactionRepository);
        
        // Add observers (Observer Pattern)
        setupObservers(libraryService);
        
        // Initialize search service (Strategy Pattern)
        SearchService searchService = new SearchServiceImpl(bookRepository, patronRepository);
        
        // Demonstrate functionality
        demonstrateBookManagement(libraryService);
        demonstratePatronManagement(libraryService);
        demonstrateLendingProcess(libraryService);
        demonstrateSearchFunctionality(searchService);
        demonstrateObserverPattern(libraryService);
        
        System.out.println("\n=== Enhanced System Demo Complete ===");
        System.out.println("Design Patterns Demonstrated:");
        System.out.println("✓ Repository Pattern - Data access abstraction");
        System.out.println("✓ Strategy Pattern - Different search algorithms");
        System.out.println("✓ Observer Pattern - Event notifications");
        System.out.println("✓ SOLID Principles - Throughout the codebase");
    }
    
    private static void setupObservers(EnhancedLibraryService service) {
        System.out.println("--- Setting up Observer Pattern ---");
        
        // Add different types of observers
        service.addObserver(new EmailObserver("LibrarianEmail"));
        service.addObserver(new LogObserver("SystemLogger"));
        service.addObserver(new EmailObserver("PatronNotifications"));
        
        System.out.println("Added Email and Log observers for notifications\n");
    }
    
    private static void demonstrateBookManagement(EnhancedLibraryService service) {
        System.out.println("--- Book Management with Events ---");
        
        // Add books (will trigger events)
        Book book1 = new Book("1", "The Great Gatsby", "F. Scott Fitzgerald", "978-0-7432-7356-5", 1925);
        Book book2 = new Book("2", "To Kill a Mockingbird", "Harper Lee", "978-0-06-112008-4", 1960);
        Book book3 = new Book("3", "1984", "George Orwell", "978-0-452-28423-4", 1949);
        Book book4 = new Book("4", "Pride and Prejudice", "Jane Austen", "978-0-14-143951-8", 1813);
        
        service.addBook(book1);
        service.addBook(book2);
        service.addBook(book3);
        service.addBook(book4);
        
        System.out.println("\nAdded " + service.getAllBooks().size() + " books to the library.");
    }
    
    private static void demonstratePatronManagement(EnhancedLibraryService service) {
        System.out.println("\n--- Patron Management with Events ---");
        
        // Add patrons (will trigger events)
        Patron patron1 = new Patron("1", "John Doe", "john.doe@email.com", "555-0123");
        Patron patron2 = new Patron("2", "Jane Smith", "jane.smith@email.com", "555-0456");
        Patron patron3 = new Patron("3", "Alice Johnson", "alice.johnson@email.com", "555-0789");
        
        service.addPatron(patron1);
        service.addPatron(patron2);
        service.addPatron(patron3);
        
        System.out.println("\nAdded " + service.getAllPatrons().size() + " patrons to the system.");
    }
    
    private static void demonstrateLendingProcess(EnhancedLibraryService service) {
        System.out.println("\n--- Lending Process with Events ---");
        
        // Checkout books (will trigger events)
        service.checkoutBook("1", "1"); // John checks out The Great Gatsby
        service.checkoutBook("2", "2"); // Jane checks out To Kill a Mockingbird
        service.checkoutBook("3", "3"); // Alice checks out 1984
        
        System.out.println("\nBooks checked out successfully!");
        
        // Return a book (will trigger events)
        System.out.println("\nReturning 'The Great Gatsby':");
        service.returnBook("1");
    }
    
    private static void demonstrateSearchFunctionality(SearchService searchService) {
        System.out.println("\n--- Search Functionality (Strategy Pattern) ---");
        
        // Demonstrate different search strategies
        System.out.println("\n1. Search by Title:");
        searchService.searchBooksByTitle("gatsby").forEach(book -> 
            System.out.println("  - " + book.getTitle() + " by " + book.getAuthor()));
        
        System.out.println("\n2. Search by Author:");
        searchService.searchBooksByAuthor("lee").forEach(book -> 
            System.out.println("  - " + book.getTitle() + " by " + book.getAuthor()));
        
        System.out.println("\n3. Search by ISBN:");
        Book foundBook = searchService.searchBookByISBN("978-0-452-28423-4");
        if (foundBook != null) {
            System.out.println("  - Found: " + foundBook.getTitle());
        }
        
        System.out.println("\n4. General Search (all strategies):");
        searchService.searchBooks("jane").forEach(book -> 
            System.out.println("  - " + book.getTitle() + " by " + book.getAuthor()));
    }
    
    private static void demonstrateObserverPattern(EnhancedLibraryService service) {
        System.out.println("\n--- Observer Pattern - Overdue Check ---");
        
        // Simulate checking for overdue books
        System.out.println("Checking for overdue books...");
        service.checkOverdueBooks();
        
        System.out.println("\nNote: In a real system, books would be overdue after their due date.");
        System.out.println("The Observer pattern ensures all stakeholders are notified of important events.");
    }
}
