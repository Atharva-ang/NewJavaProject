package service;

import exception.NotFoundException;
import model.BookCopy;
import model.Loan;
import model.Patron;
import repository.BookCopyRepository;
import repository.LoanRepository;
import repository.PatronRepository;

import java.time.Instant;
import java.util.List;

public class LendingService {
    private final PatronRepository patronRepository;
    private final BookCopyRepository bookCopyRepository;
    private final LoanRepository loanRepository; // <-- The new dependency

    // The constructor is updated to accept the new repository
    public LendingService(PatronRepository patronRepository, BookCopyRepository bookCopyRepository, LoanRepository loanRepository) {
        this.patronRepository = patronRepository;
        this.bookCopyRepository = bookCopyRepository;
        this.loanRepository = loanRepository;
    }

    public void checkoutBook(Long patronId, String bookBarcode) {
        Patron patron = patronRepository.findById(patronId)
                .orElseThrow(() -> new NotFoundException("Patron with ID " + patronId + " not found."));

        BookCopy bookCopy = bookCopyRepository.findByBarcode(bookBarcode)
                .orElseThrow(() -> new NotFoundException("Book copy with barcode " + bookBarcode + " not found."));

        synchronized (bookCopy) {
            // The original logic remains the same
            patron.borrowCopy(bookCopy);

            // --- NEW LOGIC ---
            // After a successful borrow, create the official "receipt"
            Loan loan = new Loan(patron.getId(), bookCopy.getBarcode(), Instant.now());
            loanRepository.save(loan);
            System.out.println("LOG: Created new loan record for Patron " + patron.getId());
        }
    }

    public void returnBook(Long patronId, String bookBarcode) {
        Patron patron = patronRepository.findById(patronId)
                .orElseThrow(() -> new NotFoundException("Patron with ID " + patronId + " not found."));

        BookCopy bookCopy = bookCopyRepository.findByBarcode(bookBarcode)
                .orElseThrow(() -> new NotFoundException("Book copy with barcode " + bookBarcode + " not found."));

        synchronized (bookCopy) {
            // The original logic remains the same
            patron.returnCopy(bookCopy);

            // --- NEW LOGIC ---
            // Find the active loan for this book and patron to mark it as returned.
            // An active loan is one that has not yet been returned (returnDate is null).
            loanRepository.findByPatronId(patronId)
                    .stream() // Turn the list of loans into a stream
                    .filter(loan -> loan.getBookCopyBarcode().equals(bookBarcode) && loan.getReturnDate() == null) // Find the specific, active loan
                    .findFirst() // Get the first (and should be only) match
                    .ifPresent(activeLoan -> { // If we found it, execute this block
                        activeLoan.setReturnDate(Instant.now());
                        loanRepository.save(activeLoan); // Save the updated loan
                        System.out.println("LOG: Closed loan record for Patron " + patron.getId());
                    });
        }
    }
}