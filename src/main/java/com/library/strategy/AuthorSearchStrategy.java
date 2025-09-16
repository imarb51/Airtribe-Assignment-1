package com.library.strategy;

import com.library.entity.Book;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Strategy for searching books by author.
 */
public class AuthorSearchStrategy implements SearchStrategy {
    
    @Override
    public List<Book> search(List<Book> books, String searchTerm) {
        if (books == null || searchTerm == null || searchTerm.trim().isEmpty()) {
            return books != null ? books : List.of();
        }
        
        String lowerSearchTerm = searchTerm.toLowerCase().trim();
        return books.stream()
                .filter(book -> book.getAuthor() != null && 
                               book.getAuthor().toLowerCase().contains(lowerSearchTerm))
                .collect(Collectors.toList());
    }
}
