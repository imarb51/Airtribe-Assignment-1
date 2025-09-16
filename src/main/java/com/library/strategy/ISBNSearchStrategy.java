package com.library.strategy;

import com.library.entity.Book;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Strategy for searching books by ISBN.
 */
public class ISBNSearchStrategy implements SearchStrategy {
    
    @Override
    public List<Book> search(List<Book> books, String searchTerm) {
        if (books == null || searchTerm == null || searchTerm.trim().isEmpty()) {
            return books != null ? books : List.of();
        }
        
        String cleanSearchTerm = searchTerm.trim();
        return books.stream()
                .filter(book -> book.getIsbn() != null && 
                               book.getIsbn().equals(cleanSearchTerm))
                .collect(Collectors.toList());
    }
}
