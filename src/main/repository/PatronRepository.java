// In package: com.yourname.library.main.repository
package main.repository;

import main.model.Patron;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class PatronRepository {
    // Thread-safe map for our in-memory storage
    private final ConcurrentHashMap<Long, Patron> patrons = new ConcurrentHashMap<>();
    // Thread-safe way to generate unique IDs
    private final AtomicLong idCounter = new AtomicLong();

    public Patron save(Patron patron) {
        if (patron.getId() == null) {
            long id = idCounter.incrementAndGet();
            patron.setId(id);
        }
        patrons.put(patron.getId(), patron);
        return patron;
    }

    public Optional<Patron> findById(Long id) {
        return Optional.ofNullable(patrons.get(id));
    }
}