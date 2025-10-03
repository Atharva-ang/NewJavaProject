package main.Library;

import main.demo.DataInitializer;
import main.model.Book;
import main.model.Patron;
import main.model.BookCopy;
import main.repository.*;
import main.service.LendingService;
import main.service.ReservationService;
import main.service.SearchService;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Main {
    public static final Logger logger = LoggerFactory.getLogger(Main.class);
    public static void main(String[] args) {

        logger.info("--- Library System Simulation Starting ---");

        // 1. SETUP PHASE: Build the library's infrastructure
        BookRepository bookRepository = new BookRepository();
        BookCopyRepository bookCopyRepository = new BookCopyRepository();
        PatronRepository patronRepository = new PatronRepository();
        LoanRepository loanRepository = new LoanRepository();
        ReservationRepository reservationRepository = new ReservationRepository();

        LendingService lendingService = new LendingService(patronRepository, bookCopyRepository, loanRepository);
        SearchService searchService = new SearchService(bookRepository);
        ReservationService reservationService = new ReservationService(reservationRepository, bookRepository, bookCopyRepository);

        // 2. ACTIVATE OBSERVER PATTERN
        lendingService.registerObserver(reservationService);

        // 3. DATA POPULATION
        DataInitializer.loadInitialData(bookRepository, bookCopyRepository, patronRepository);
        // Let's add one more patron for our test
        Patron charlie = new Patron("Charlie", "charlie@example.com", "MEM-003", 3);
        patronRepository.save(charlie);

        logger.info("\n--- Library is Stocked and Patrons Registered ---");

        // 4. SIMULATION PHASE: RESERVATIONS
        logger.info("\n--- SIMULATION: RESERVATION TEST ---");

        // First, let's get all the objects we'll need for this simulation
        Patron alice = patronRepository.findById(1L).get();
        Patron bob = patronRepository.findById(2L).get();
        Book theHobbit = bookRepository.findById(1L).get();
        Book dune = bookRepository.findById(2L).get();
        BookCopy hobbitCopy1 = bookCopyRepository.findByBarcode("BC-001").get();
        BookCopy hobbitCopy2 = bookCopyRepository.findByBarcode("BC-002").get();

        // a. Create scarcity: Check out all copies of "The Hobbit"
        logger.info("\nStep A: Alice and Bob check out all copies of 'The Hobbit'...");
        lendingService.checkoutBook(alice.getId(), hobbitCopy1.getBarcode());
        lendingService.checkoutBook(bob.getId(), hobbitCopy2.getBarcode());

        // b. Failed reservation: Charlie tries to reserve "Dune", which is available.
        logger.info("\nStep B: Charlie tries to reserve 'Dune' (should fail)...");
        reservationService.makeReservation(charlie.getId(), dune.getId());

        // c. Successful reservation: Charlie reserves "The Hobbit", which is unavailable.
        logger.info("\nStep C: Charlie reserves 'The Hobbit' (should succeed)...");
        reservationService.makeReservation(charlie.getId(), theHobbit.getId());

        // d. Trigger notification: Alice returns her copy of "The Hobbit".
        logger.info("\nStep D: Alice returns her copy of 'The Hobbit' (should trigger notification)...");
        lendingService.returnBook(alice.getId(), hobbitCopy1.getBarcode());

        logger.info("\n--- Library System Simulation Finished ---");
    }
}