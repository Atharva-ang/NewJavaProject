// In package: com.yourname.library.main.repository
package main.repository;

import main.model.BookCopy;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;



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

    public List<BookCopy> findByBookId(Long  bookId) {
        return copies.values().stream().filter(copy -> copy.getBook().getId().equals(bookId)).collect(Collectors.toList());
    }
}