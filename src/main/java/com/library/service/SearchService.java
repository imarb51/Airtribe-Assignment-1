package com.library.service;

import com.library.entity.Book;
import com.library.entity.Patron;
import java.util.List;

/**
 * Search service interface defining search operations.
 * Follows SOLID principles - ISP: focused interface with only search methods.
 */
public interface SearchService {
    
    /**
     * Search books by various criteria
     * @param criteria the search criteria
     * @return list of matching books
     */
    List<Book> searchBooks(String criteria);
    
    /**
     * Search books by title
     * @param title the book title to search for
     * @return list of matching books
     */
    List<Book> searchBooksByTitle(String title);
    
    /**
     * Search books by author
     * @param author the author name to search for
     * @return list of matching books
     */
    List<Book> searchBooksByAuthor(String author);
    
    /**
     * Search book by ISBN
     * @param isbn the ISBN to search for
     * @return the book if found, null otherwise
     */
    Book searchBookByISBN(String isbn);
    
    /**
     * Search patrons by various criteria
     * @param criteria the search criteria
     * @return list of matching patrons
     */
    List<Patron> searchPatrons(String criteria);
    
    /**
     * Search patrons by name
     * @param name the patron name to search for
     * @return list of matching patrons
     */
    List<Patron> searchPatronsByName(String name);
}
