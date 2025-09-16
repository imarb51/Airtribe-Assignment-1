package com.library.service;

import com.library.entity.Book;
import com.library.entity.Patron;
import com.library.repository.Repository;
import com.library.strategy.*;
import java.util.List;
import java.util.Optional;

/**
 * Implementation of SearchService using Strategy pattern.
 * Follows SOLID principles - allows different search strategies to be used.
 */
public class SearchServiceImpl implements SearchService {
    
    private final Repository<Book> bookRepository;
    private final Repository<Patron> patronRepository;
    
    // Strategy instances
    private final SearchStrategy titleSearchStrategy;
    private final SearchStrategy authorSearchStrategy;
    private final SearchStrategy isbnSearchStrategy;
    
    public SearchServiceImpl(Repository<Book> bookRepository, Repository<Patron> patronRepository) {
        this.bookRepository = bookRepository;
        this.patronRepository = patronRepository;
        this.titleSearchStrategy = new TitleSearchStrategy();
        this.authorSearchStrategy = new AuthorSearchStrategy();
        this.isbnSearchStrategy = new ISBNSearchStrategy();
    }
    
    @Override
    public List<Book> searchBooks(String criteria) {
        List<Book> allBooks = bookRepository.findAll();
        
        // Try all search strategies and combine results (removing duplicates)
        List<Book> titleResults = titleSearchStrategy.search(allBooks, criteria);
        List<Book> authorResults = authorSearchStrategy.search(allBooks, criteria);
        List<Book> isbnResults = isbnSearchStrategy.search(allBooks, criteria);
        
        // Combine results and remove duplicates
        titleResults.addAll(authorResults);
        titleResults.addAll(isbnResults);
        
        return titleResults.stream()
                .distinct()
                .collect(java.util.stream.Collectors.toList());
    }
    
    @Override
    public List<Book> searchBooksByTitle(String title) {
        List<Book> allBooks = bookRepository.findAll();
        return titleSearchStrategy.search(allBooks, title);
    }
    
    @Override
    public List<Book> searchBooksByAuthor(String author) {
        List<Book> allBooks = bookRepository.findAll();
        return authorSearchStrategy.search(allBooks, author);
    }
    
    @Override
    public Book searchBookByISBN(String isbn) {
        List<Book> allBooks = bookRepository.findAll();
        List<Book> results = isbnSearchStrategy.search(allBooks, isbn);
        return results.isEmpty() ? null : results.get(0);
    }
    
    @Override
    public List<Patron> searchPatrons(String criteria) {
        return patronRepository.findAll().stream()
                .filter(patron -> 
                    (patron.getName() != null && patron.getName().toLowerCase().contains(criteria.toLowerCase())) ||
                    (patron.getEmail() != null && patron.getEmail().toLowerCase().contains(criteria.toLowerCase())) ||
                    (patron.getPhone() != null && patron.getPhone().contains(criteria))
                )
                .collect(java.util.stream.Collectors.toList());
    }
    
    @Override
    public List<Patron> searchPatronsByName(String name) {
        return patronRepository.findAll().stream()
                .filter(patron -> patron.getName() != null && 
                                patron.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(java.util.stream.Collectors.toList());
    }
}
