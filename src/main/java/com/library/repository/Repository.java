package com.library.repository;

import java.util.List;
import java.util.Optional;

/**
 * Generic repository interface following Repository pattern.
 * Follows SOLID principles:
 * - SRP: Handles only data access operations
 * - OCP: Open for extension through implementation
 * - LSP: All implementations can be substituted
 * - ISP: Interface contains only necessary methods
 * - DIP: High-level modules depend on this abstraction
 */
public interface Repository<T> {
    
    /**
     * Save an entity to the repository
     * @param entity the entity to save
     * @return true if saved successfully, false otherwise
     */
    boolean save(T entity);
    
    /**
     * Find an entity by its ID
     * @param id the entity ID
     * @return Optional containing the entity if found, empty otherwise
     */
    Optional<T> findById(String id);
    
    /**
     * Find all entities in the repository
     * @return List of all entities
     */
    List<T> findAll();
    
    /**
     * Update an existing entity
     * @param entity the entity to update
     * @return true if updated successfully, false otherwise
     */
    boolean update(T entity);
    
    /**
     * Delete an entity by its ID
     * @param id the entity ID to delete
     * @return true if deleted successfully, false otherwise
     */
    boolean delete(String id);
    
    /**
     * Check if an entity exists by its ID
     * @param id the entity ID
     * @return true if exists, false otherwise
     */
    boolean exists(String id);
    
    /**
     * Count total entities in the repository
     * @return total count of entities
     */
    long count();
}
