package com.library.repository;

import com.library.entity.Patron;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Patron repository implementation using in-memory storage.
 * Follows SOLID principles and provides specific patron search methods.
 */
public class PatronRepository implements Repository<Patron> {
    
    private final Map<String, Patron> patrons;
    
    public PatronRepository() {
        this.patrons = new HashMap<>();
    }
    
    @Override
    public boolean save(Patron patron) {
        if (patron == null || patron.getId() == null) {
            return false;
        }
        patrons.put(patron.getId(), patron);
        return true;
    }
    
    @Override
    public Optional<Patron> findById(String id) {
        return Optional.ofNullable(patrons.get(id));
    }
    
    @Override
    public List<Patron> findAll() {
        return patrons.values().stream().collect(Collectors.toList());
    }
    
    @Override
    public boolean update(Patron patron) {
        if (patron == null || patron.getId() == null || !exists(patron.getId())) {
            return false;
        }
        patrons.put(patron.getId(), patron);
        return true;
    }
    
    @Override
    public boolean delete(String id) {
        return patrons.remove(id) != null;
    }
    
    @Override
    public boolean exists(String id) {
        return patrons.containsKey(id);
    }
    
    @Override
    public long count() {
        return patrons.size();
    }
    
    // Patron-specific search methods
    public Optional<Patron> findByEmail(String email) {
        return patrons.values().stream()
                .filter(patron -> patron.getEmail() != null && 
                                patron.getEmail().equalsIgnoreCase(email))
                .findFirst();
    }
    
    public Optional<Patron> findByPhone(String phone) {
        return patrons.values().stream()
                .filter(patron -> patron.getPhone() != null && 
                                patron.getPhone().equals(phone))
                .findFirst();
    }
    
    public List<Patron> findByName(String name) {
        return patrons.values().stream()
                .filter(patron -> patron.getName() != null && 
                                patron.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }
}
