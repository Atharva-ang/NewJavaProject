package main.service;

import main.exception.NotFoundException;
import main.model.Book;
import main.model.BookCopy;
import main.model.Loan;
import main.model.Patron;
import main.repository.BookCopyRepository;
import main.repository.LoanRepository;
import main.repository.PatronRepository;
import main.service.observer.Observer;
import main.service.observer.Subject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class LendingService implements Subject {
    private static final Logger logger = LoggerFactory.getLogger(LendingService.class);
    private final PatronRepository patronRepository;
    private final BookCopyRepository bookCopyRepository;
    private final LoanRepository loanRepository;

    // <-- ADD THIS: The list to store all observers (subscribers).
    private final List<Observer> observers = new ArrayList<>();

    public LendingService(PatronRepository patronRepository, BookCopyRepository bookCopyRepository, LoanRepository loanRepository) {
        this.patronRepository = patronRepository;
        this.bookCopyRepository = bookCopyRepository;
        this.loanRepository = loanRepository;
    }

    // ... checkoutBook method remains the same ...
    public void checkoutBook(Long patronId, String bookBarcode) {
        Patron patron = patronRepository.findById(patronId)
                .orElseThrow(() -> new NotFoundException("Patron with ID " + patronId + " not found."));

        BookCopy bookCopy = bookCopyRepository.findByBarcode(bookBarcode)
                .orElseThrow(() -> new NotFoundException("Book copy with barcode " + bookBarcode + " not found."));

        synchronized (bookCopy) {
            boolean success = patron.borrowCopy(bookCopy);
            if (success) {
                Loan loan = new Loan(patron.getId(), bookCopy.getBarcode(), Instant.now());
                loanRepository.save(loan);
                logger.info("LOG: Created new loan record for Patron " + patron.getId());
            }

        }
    }


    public void returnBook(Long patronId, String bookBarcode) {
        Patron patron = patronRepository.findById(patronId)
                .orElseThrow(() -> new NotFoundException("Patron with ID " + patronId + " not found."));

        BookCopy bookCopy = bookCopyRepository.findByBarcode(bookBarcode)
                .orElseThrow(() -> new NotFoundException("Book copy with barcode " + bookBarcode + " not found."));

        synchronized (bookCopy) {
            patron.returnCopy(bookCopy);

            loanRepository.findByPatronId(patronId)
                    .stream()
                    .filter(loan -> loan.getBookCopyBarcode().equals(bookBarcode) && loan.getReturnDate() == null)
                    .findFirst()
                    .ifPresent(activeLoan -> {
                        activeLoan.setReturnDate(Instant.now());
                        loanRepository.save(activeLoan);
                        logger.info("LOG: Closed loan record for Patron " + patron.getId());
                    });

            // <-- ADD THIS: Announce that this book has been returned.
            notifyObservers(bookCopy.getBook());
        }
    }

    @Override
    public void registerObserver(Observer observer) {
        observers.add(observer);
        logger.info("LOG: An observer has been registered.");
    }

    @Override
    public void unregisterObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(Book book) {
        for (Observer observer : observers) {
            observer.update(book);
        }
    }
}