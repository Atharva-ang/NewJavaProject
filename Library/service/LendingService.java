// In package: com.yourname.library.service
package service;

import exception.NotFoundException;
import model.BookCopy;
import model.Patron;
import repository.BookCopyRepository;
import repository.PatronRepository;

public class LendingService {
    private final PatronRepository patronRepository;
    private final BookCopyRepository bookCopyRepository;

    public LendingService(PatronRepository patronRepository, BookCopyRepository bookCopyRepository) {
        this.patronRepository = patronRepository;
        this.bookCopyRepository = bookCopyRepository;
    }

    public void checkoutBook(Long patronId, String bookBarcode) {
        // Step 1: Find the objects. The service's main job.
        Patron patron = patronRepository.findById(patronId)
                .orElseThrow(() -> new NotFoundException("Patron with ID " + patronId + " not found."));

        BookCopy bookCopy = bookCopyRepository.findByBarcode(bookBarcode)
                .orElseThrow(() -> new NotFoundException("Book copy with barcode " + bookBarcode + " not found."));

        // Step 2: Handle concurrency. Your plan's simplest, most effective suggestion.
        // We synchronize on the specific bookCopy object. This means two people can't
        // check out the *same copy* at the same time, but they can check out
        // *different copies* concurrently. This is efficient.
        synchronized (bookCopy) {
            // Step 3: Let the objects do the work. The CORRECT workflow.
            patron.borrowCopy(bookCopy);
        }
        // Note: We don't need to "save" the objects again because we are modifying the
        // objects that are already in the repository maps. Java passes these by reference.
    }

    public void returnBook(Long patronId, String bookBarcode) {
        Patron patron = patronRepository.findById(patronId)
                .orElseThrow(() -> new NotFoundException("Patron with ID " + patronId + " not found."));

        BookCopy bookCopy = bookCopyRepository.findByBarcode(bookBarcode)
                .orElseThrow(() -> new NotFoundException("Book copy with barcode " + bookBarcode + " not found."));

        // No need to synchronize on return, as the state changes are less critical,
        // but it's good practice to be consistent.
        synchronized (bookCopy) {
            patron.returnCopy(bookCopy);
        }
    }
}