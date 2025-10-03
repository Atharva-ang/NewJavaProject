package main.service.observer;

import main.model.Book;

// Any class that is BEING OBSERVED must implement this.
public interface Subject {
    void registerObserver(Observer observer);
    void unregisterObserver(Observer observer);
    void notifyObservers(Book book);
}