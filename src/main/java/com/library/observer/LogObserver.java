package com.library.observer;

/**
 * Console logging observer implementation.
 * Follows SOLID principles - SRP: handles only console logging
 */
public class LogObserver implements Observer {
    
    private final String loggerName;
    
    public LogObserver(String loggerName) {
        this.loggerName = loggerName;
    }
    
    @Override
    public void update(LibraryEvent event) {
        // In a real implementation, this would use a proper logging framework
        System.out.println(String.format("[LOG-%s] %s - %s", 
                                        loggerName, 
                                        event.getTimestamp(), 
                                        event.toString()));
    }
}
