package com.library.strategy;

import com.library.entity.Book;
import java.util.List;

/**
 * Strategy interface for different search algorithms.
 * Follows Strategy pattern and SOLID principles.
 */
public interface SearchStrategy {
    
    /**
     * Search for books based on the given criteria and search term
     * @param books the list of books to search in
     * @param searchTerm the term to search for
     * @return list of matching books
     */
    List<Book> search(List<Book> books, String searchTerm);
}
