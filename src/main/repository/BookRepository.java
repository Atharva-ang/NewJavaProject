// In package: com.yourname.library.main.repository
package main.repository;

import main.model.Book;

import java.util.Collection;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class BookRepository {
    // We'll use our thread-safe map. The key is the Book's unique ID.
    private final ConcurrentHashMap<Long, Book> books = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong();

    public Book save(Book book) {
        if (book.getId() == null) {
            long id = idCounter.incrementAndGet();
            book.setId(id);
        }
        books.put(book.getId(), book);
        return book;
    }

    public Optional<Book> findById(Long id) {
        return Optional.ofNullable(books.get(id));
    }

    // A new method to get ALL books, which our SearchService will need.
    public Collection<Book> findAll() {
        return books.values();
    }
}