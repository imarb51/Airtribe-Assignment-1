# Library Management System

A comprehensive Library Management System implemented in Java demonstrating Object-Oriented Programming (OOP) principles, SOLID design principles, and multiple design patterns.

## 📚 Project Overview

This Library Management System provides a complete solution for managing books, patrons, and lending processes in a library environment. The system showcases advanced Java programming concepts and software design principles.

## 🎯 Features

### Core Functionality
- **Book Management**: Add, remove, update, and search books
- **Patron Management**: Register patrons and track their borrowing history
- **Lending Process**: Check out and return books with transaction tracking
- **Inventory Management**: Real-time tracking of available and borrowed books
- **Search System**: Multiple search strategies (by title, author, ISBN)

### Advanced Features
- **Event Notifications**: Observer pattern for real-time notifications
- **Multi-search Strategies**: Strategy pattern for flexible search options
- **Transaction History**: Complete audit trail of all library operations
- **Status Management**: Comprehensive book and transaction status tracking

## 🏗️ Architecture & Design Patterns

### Design Patterns Implemented
1. **Repository Pattern**: Data access abstraction
2. **Observer Pattern**: Event notification system
3. **Strategy Pattern**: Multiple search algorithms
4. **Dependency Injection**: Service layer dependencies

### SOLID Principles Applied
- **SRP**: Single Responsibility Principle - Each class has one responsibility
- **OCP**: Open/Closed Principle - Open for extension, closed for modification
- **LSP**: Liskov Substitution Principle - Proper inheritance and substitutability
- **ISP**: Interface Segregation Principle - Focused, minimal interfaces
- **DIP**: Dependency Inversion Principle - Depend on abstractions, not concretions

## 🎨 Class Diagram & Relationships

```
┌─────────────────────────────────────────────────────────────────────────────────────┐
│                           LIBRARY MANAGEMENT SYSTEM                                │
│                              CLASS RELATIONSHIPS                                   │
└─────────────────────────────────────────────────────────────────────────────────────┘

┌──────────────────┐    ┌──────────────────┐    ┌──────────────────┐
│      Book        │    │     Patron       │    │   Transaction    │
├──────────────────┤    ├──────────────────┤    ├──────────────────┤
│ - id: String     │    │ - id: String     │    │ - id: String     │
│ - title: String  │    │ - name: String   │    │ - bookId: String │
│ - author: String │    │ - email: String  │    │ - patronId: String│
│ - isbn: String   │    │ - phone: String  │    │ - checkoutDate   │
│ - publicationYear│    │ - address: String│    │ - dueDate        │
│ - status: BookSts│    │ - joinDate       │    │ - returnDate     │
│ - branchId: String│    │ - borrowHistory  │    │ - status: TranSts│
├──────────────────┤    ├──────────────────┤    ├──────────────────┤
│ + getters()      │    │ + getters()      │    │ + getters()      │
│ + setters()      │    │ + setters()      │    │ + setters()      │
│ + equals()       │    │ + equals()       │    │ + equals()       │
│ + hashCode()     │    │ + hashCode()     │    │ + hashCode()     │
│ + toString()     │    │ + toString()     │    │ + toString()     │
└──────────────────┘    └──────────────────┘    └──────────────────┘
         │                        │                        │
         │                        │                        │
         ▼                        ▼                        ▼
┌──────────────────┐    ┌──────────────────┐    ┌──────────────────┐
│   BookStatus     │    │                  │    │TransactionStatus │
│    (enum)        │    │                  │    │     (enum)       │
├──────────────────┤    │                  │    ├──────────────────┤
│ AVAILABLE        │    │                  │    │ ACTIVE           │
│ CHECKED_OUT      │    │                  │    │ RETURNED         │
│ RESERVED         │    │                  │    │ OVERDUE          │
│ MAINTENANCE      │    │                  │    │ LOST             │
│ LOST             │    │                  │    │ RENEWED          │
└──────────────────┘    │                  │    └──────────────────┘
                        │                  │
                        │                  │
        ┌───────────────────────────────────────────────────────────┐
        │                    REPOSITORY LAYER                       │
        └───────────────────────────────────────────────────────────┘

                    ┌──────────────────────────┐
                    │    Repository<T>         │
                    │     (interface)          │
                    ├──────────────────────────┤
                    │ + save(T): boolean       │
                    │ + findById(String): T    │
                    │ + findAll(): List<T>     │
                    │ + update(T): boolean     │
                    │ + delete(String): boolean│
                    │ + exists(String): boolean│
                    └──────────────────────────┘
                               ▲
                               │ implements
        ┌──────────────────────┼──────────────────────────────────────┐
        │                      │                                      │
        ▼                      ▼                                      ▼
┌──────────────────┐  ┌──────────────────┐  ┌──────────────────────────┐
│  BookRepository  │  │ PatronRepository │  │ TransactionRepository    │
├──────────────────┤  ├──────────────────┤  ├──────────────────────────┤
│- books: Map<>    │  │- patrons: Map<>  │  │- transactions: Map<>     │
├──────────────────┤  ├──────────────────┤  ├──────────────────────────┤
│+ save()          │  │+ save()          │  │+ save()                  │
│+ findById()      │  │+ findById()      │  │+ findById()              │
│+ findAll()       │  │+ findAll()       │  │+ findAll()               │
│+ update()        │  │+ update()        │  │+ update()                │
│+ delete()        │  │+ delete()        │  │+ delete()                │
│+ searchByTitle() │  │+ searchByEmail() │  │+ findByBookId()          │
│+ searchByAuthor()│  │+ searchByName()  │  │+ findByPatronId()        │
│+ searchByISBN()  │  │                  │  │+ findActiveTransactions()│
└──────────────────┘  └──────────────────┘  └──────────────────────────┘

        ┌───────────────────────────────────────────────────────────┐
        │                     SERVICE LAYER                         │
        └───────────────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────────────────────────────────────┐
│                          LibraryService                                        │
├─────────────────────────────────────────────────────────────────────────────────┤
│ - bookRepository: Repository<Book>                                              │
│ - patronRepository: Repository<Patron>                                          │
│ - transactionRepository: Repository<Transaction>                                │
├─────────────────────────────────────────────────────────────────────────────────┤
│ + addBook(Book): boolean                                                        │
│ + addPatron(Patron): boolean                                                    │
│ + checkoutBook(String, String): boolean                                        │
│ + returnBook(String): boolean                                                   │
│ + getAllBooks(): List<Book>                                                     │
│ + getAllPatrons(): List<Patron>                                                 │
│ + getAvailableBooks(): List<Book>                                               │
└─────────────────────────────────────────────────────────────────────────────────┘
                                    ▲
                                    │ extends
                                    │
┌─────────────────────────────────────────────────────────────────────────────────┐
│                      EnhancedLibraryService                                     │
│                        implements Observable                                    │
├─────────────────────────────────────────────────────────────────────────────────┤
│ - observers: List<Observer>                                                     │
├─────────────────────────────────────────────────────────────────────────────────┤
│ + addObserver(Observer): void                                                   │
│ + removeObserver(Observer): void                                                │
│ + notifyObservers(LibraryEvent): void                                          │
│ + checkOverdueBooks(): void                                                     │
│ + addBook(Book): boolean        // Override with events                        │
│ + addPatron(Patron): boolean    // Override with events                        │
│ + checkoutBook(String, String): boolean // Override with events                │
│ + returnBook(String): boolean   // Override with events                        │
└─────────────────────────────────────────────────────────────────────────────────┘

        ┌───────────────────────────────────────────────────────────┐
        │                   OBSERVER PATTERN                        │
        └───────────────────────────────────────────────────────────┘

    ┌──────────────────┐                    ┌──────────────────────┐
    │   Observable     │                    │      Observer        │
    │  (interface)     │                    │    (interface)       │
    ├──────────────────┤                    ├──────────────────────┤
    │ + addObserver()  │◄─────────────────►│ + update(Event)      │
    │ + removeObserver()│                    └──────────────────────┘
    │ + notifyObservers()│                              ▲
    └──────────────────┘                              │ implements
            ▲                                         │
            │ implements                  ┌───────────┴───────────┐
            │                            │                       │
    ┌───────┴──────────┐                 ▼                       ▼
    │EnhancedLibraryService│      ┌──────────────────┐  ┌──────────────────┐
    │                  │          │  EmailObserver   │  │   LogObserver    │
    │                  │          ├──────────────────┤  ├──────────────────┤
    │                  │          │- name: String    │  │- name: String    │
    │                  │          ├──────────────────┤  ├──────────────────┤
    │                  │          │+ update(Event)   │  │+ update(Event)   │
    └──────────────────┘          └──────────────────┘  └──────────────────┘

    ┌──────────────────────────────────────────────────────────────────────────┐
    │                         LibraryEvent                                     │
    ├──────────────────────────────────────────────────────────────────────────┤
    │ - eventType: EventType                                                   │
    │ - message: String                                                        │
    │ - timestamp: LocalDateTime                                               │
    │ - bookId: String                                                         │
    │ - patronId: String                                                       │
    ├──────────────────────────────────────────────────────────────────────────┤
    │ + EventType: BOOK_ADDED, BOOK_CHECKED_OUT, BOOK_RETURNED,               │
    │              PATRON_REGISTERED, OVERDUE_CHECK                           │
    └──────────────────────────────────────────────────────────────────────────┘

        ┌───────────────────────────────────────────────────────────┐
        │                  STRATEGY PATTERN                         │
        └───────────────────────────────────────────────────────────┘

                    ┌──────────────────────────┐
                    │   SearchStrategy         │
                    │    (interface)           │
                    ├──────────────────────────┤
                    │+ search(List<Book>,      │
                    │         String): List<>  │
                    └──────────────────────────┘
                               ▲
                               │ implements
        ┌──────────────────────┼──────────────────────┬──────────────────────┐
        │                      │                      │                      │
        ▼                      ▼                      ▼                      ▼
┌──────────────────┐  ┌──────────────────┐  ┌──────────────────┐  ┌─────────────────┐
│TitleSearchStrategy│  │AuthorSearchStrategy│ │ISBNSearchStrategy│  │   SearchService │
├──────────────────┤  ├──────────────────┤  ├──────────────────┤  │   (interface)   │
│+ search()        │  │+ search()        │  │+ search()        │  ├─────────────────┤
└──────────────────┘  └──────────────────┘  └──────────────────┘  │+ searchBooks()  │
                                                                   │+ searchByTitle()│
                                                                   │+ searchByAuthor()│
                                                                   │+ searchByISBN() │
                                                                   └─────────────────┘
                                                                            ▲
                                                                            │ implements
                                                                   ┌────────┴────────┐
                                                                   │ SearchServiceImpl│
                                                                   ├─────────────────┤
                                                                   │- bookRepository │
                                                                   │- patronRepository│
                                                                   │- titleStrategy  │
                                                                   │- authorStrategy │
                                                                   │- isbnStrategy   │
                                                                   ├─────────────────┤
                                                                   │+ searchBooks()  │
                                                                   │+ searchByTitle()│
                                                                   │+ searchByAuthor()│
                                                                   │+ searchByISBN() │
                                                                   └─────────────────┘

        ┌───────────────────────────────────────────────────────────┐
        │               APPLICATION LAYER                            │
        └───────────────────────────────────────────────────────────┘

    ┌─────────────────────────┐         ┌─────────────────────────────┐
    │  LibraryManagementApp   │         │   EnhancedLibraryApp        │
    │      (Basic Demo)       │         │    (Full Demo)              │
    ├─────────────────────────┤         ├─────────────────────────────┤
    │ + main(String[])        │         │ + main(String[])            │
    │ + demonstrateBasic()    │         │ + setupObservers()          │
    └─────────────────────────┘         │ + demonstrateBookMgmt()     │
                                        │ + demonstratePatronMgmt()   │
                                        │ + demonstrateLending()      │
                                        │ + demonstrateSearch()       │
                                        │ + demonstrateObserver()     │
                                        └─────────────────────────────┘

        ┌───────────────────────────────────────────────────────────┐
        │                   RELATIONSHIPS LEGEND                    │
        └───────────────────────────────────────────────────────────┘

        ▲ -------- implements/extends (inheritance)
        ◄────────► uses/association
        ◆ -------- composition (has-a, strong)
        ◇ -------- aggregation (has-a, weak)
```

### Key Relationships Explained:

1. **Entity Layer**: `Book`, `Patron`, `Transaction` are core domain objects with enum status types
2. **Repository Layer**: Generic `Repository<T>` interface implemented by specific repositories
3. **Service Layer**: `LibraryService` uses repositories, `EnhancedLibraryService` extends it with Observer pattern
4. **Observer Pattern**: `Observable` interface implemented by service, `Observer` interface implemented by notification classes
5. **Strategy Pattern**: `SearchStrategy` interface with multiple implementations used by `SearchService`
6. **Application Layer**: Main classes that orchestrate and demonstrate the system functionality

## 📁 Project Structure

```
src/main/java/com/library/
├── EnhancedLibraryApp.java         # Main application demonstrating all features
├── LibraryManagementApp.java       # Basic application
├── entity/                         # Domain entities
│   ├── Book.java                   # Book entity with attributes
│   ├── BookStatus.java             # Book status enumeration
│   ├── Patron.java                 # Library patron entity
│   ├── Transaction.java            # Transaction entity
│   └── TransactionStatus.java      # Transaction status enumeration
├── observer/                       # Observer pattern implementation
│   ├── Observer.java               # Observer interface
│   ├── Observable.java             # Observable interface
│   ├── LibraryEvent.java           # Event data class
│   ├── EmailObserver.java          # Email notification observer
│   └── LogObserver.java            # Logging observer
├── repository/                     # Data access layer
│   ├── Repository.java             # Generic repository interface
│   ├── BookRepository.java         # Book data access
│   ├── PatronRepository.java       # Patron data access
│   └── TransactionRepository.java  # Transaction data access
├── service/                        # Business logic layer
│   ├── LibraryService.java         # Basic library service
│   ├── EnhancedLibraryService.java # Enhanced service with events
│   ├── SearchService.java          # Search service interface
│   └── SearchServiceImpl.java      # Search service implementation
└── strategy/                       # Strategy pattern for search
    ├── SearchStrategy.java         # Strategy interface
    ├── TitleSearchStrategy.java    # Title-based search
    ├── AuthorSearchStrategy.java   # Author-based search
    └── ISBNSearchStrategy.java     # ISBN-based search
```

## 🚀 Getting Started

### Prerequisites
- Java 8 or higher
- Command line access (Windows CMD, PowerShell, or Git Bash)

### Installation & Execution

1. **Navigate to the project directory**:
   ```bash
   cd "C:\Users\imran\Downloads\java"
   ```

2. **Compile the project**:
   ```bash
   javac -cp "src/main/java" -d "src/main/java" src/main/java/com/library/entity/*.java src/main/java/com/library/observer/*.java src/main/java/com/library/repository/*.java src/main/java/com/library/service/*.java src/main/java/com/library/strategy/*.java src/main/java/com/library/*.java
   ```

3. **Run the Enhanced Application**:
   ```bash
   java -cp "src/main/java" com.library.EnhancedLibraryApp
   ```

4. **Run the Basic Application** (alternative):
   ```bash
   java -cp "src/main/java" com.library.LibraryManagementApp
   ```
