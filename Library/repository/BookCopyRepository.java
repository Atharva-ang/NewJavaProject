// In package: com.yourname.library.repository
package repository;

import model.BookCopy;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class BookCopyRepository {
    // Barcode is the unique key for a physical copy
    private final ConcurrentHashMap<String, BookCopy> copies = new ConcurrentHashMap<>();

    public BookCopy save(BookCopy copy) {
        // We assume barcode is always present and unique
        copies.put(copy.getBarcode(), copy);
        return copy;
    }

    public Optional<BookCopy> findByBarcode(String barcode) {
        return Optional.ofNullable(copies.get(barcode));
    }
}