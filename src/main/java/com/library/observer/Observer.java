package com.library.observer;

/**
 * Observer interface for the Observer pattern.
 * Follows SOLID principles - ISP: focused interface
 */
public interface Observer {
    
    /**
     * Update method called when an event occurs
     * @param event the event that occurred
     */
    void update(LibraryEvent event);
}
