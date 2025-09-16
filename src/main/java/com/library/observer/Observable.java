package com.library.observer;

/**
 * Observable interface for the Observer pattern.
 * Follows SOLID principles - ISP: focused interface for observables
 */
public interface Observable {
    
    /**
     * Add an observer to the notification list
     * @param observer the observer to add
     */
    void addObserver(Observer observer);
    
    /**
     * Remove an observer from the notification list
     * @param observer the observer to remove
     */
    void removeObserver(Observer observer);
    
    /**
     * Notify all observers of an event
     * @param event the event to notify about
     */
    void notifyObservers(LibraryEvent event);
}
