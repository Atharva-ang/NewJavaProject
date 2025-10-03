package main.service.observer;

import main.model.Book;

// Any class that wants to OBSERVE an event must implement this.
public interface Observer {
    void update(Book returnedBook);
}