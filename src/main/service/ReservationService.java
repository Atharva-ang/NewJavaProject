package main.service;

import main.model.*;
import main.repository.BookCopyRepository;
import main.repository.BookRepository;
import main.repository.ReservationRepository;
import main.service.observer.Observer;

import java.util.List;
import java.util.Optional;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.slf4j.LoggerFactory.getLogger;


public class ReservationService implements Observer {
    private static final Logger logger = getLogger(ReservationService.class);

    // 1. Fields (Ingredients) go at the top of the class.
    private final ReservationRepository reservationRepository;
    private final BookRepository bookRepository;
    private final BookCopyRepository bookCopyRepository;

    // 2. The Constructor comes after the fields.
    public ReservationService(ReservationRepository reservationRepository, BookRepository bookRepository, BookCopyRepository bookCopyRepository) {
        this.reservationRepository = reservationRepository;
        this.bookRepository = bookRepository;
        this.bookCopyRepository = bookCopyRepository;
    }

    public void makeReservation(Long patronId, Long bookId) {
        // We will fill this in next.
        if(bookRepository.findById(bookId).isEmpty()){
            logger.info("Book with ID " + bookId + " not found.");
            return;
        }
        List<BookCopy> bookCopies = bookCopyRepository.findByBookId(bookId);
        boolean isAnyCopyAvailable = bookCopyRepository.findByBookId(bookId).stream().anyMatch(copy -> copy.getStatus() == BookStatus.AVAILABLE);
        if(isAnyCopyAvailable){
            logger.info("Book is been marked as available.");
        }else{
            logger.info("Reservation has been marked as available.");
            Reservation reservation = new Reservation(patronId, bookId);
            reservationRepository.save(reservation);
            logger.info("Reservation done.");
        }
        logger.info("LOG: A patron is attempting to reserve book ID: " + bookId);
    }

    // 3. Methods (Instruction Steps) come after the constructor.
    @Override
    public void update(Book returnedBook) {
        logger.info("NOTIFICATION: ReservationService received an update for returned book: '" + returnedBook.getTitle() + "'");

        // --- ALL THE LOGIC MOVED INSIDE THIS METHOD ---
        Optional<Reservation> nextInQueue = reservationRepository.findNextPendingReservationForBook(returnedBook.getId());

        nextInQueue.ifPresent(reservation -> {
            reservation.setStatus(ReservationStatus.FULFILLED);
            reservationRepository.save(reservation);

            // In a real system, you'd send an email. For now, we log to the console.
            logger.info("!!! NOTIFICATION TO PATRON " + reservation.getPatronId() + " !!!");
            logger.info("The book you reserved, '" + returnedBook.getTitle() + "', is now available for pickup.");
        });
    }

}