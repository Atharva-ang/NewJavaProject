package main.repository;

import main.model.Reservation;
import main.model.ReservationStatus;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

public class ReservationRepository {

    private final ConcurrentHashMap<Long, Reservation> reservationMap = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong();

    public Reservation save(Reservation reservation) {
        if (reservation.getId() == null) {
            long newId = idCounter.incrementAndGet();
            reservation.setId(newId);
        }
        reservationMap.put(reservation.getId(), reservation);
        return reservation;
    }

    public Optional<Reservation> findById(Long reservationId) {
        return Optional.ofNullable(reservationMap.get(reservationId));
    }

    public List<Reservation> findByBookId(Long bookId) {
        return reservationMap.values()
                .stream()
                .filter(reservation -> reservation.getBookId().equals(bookId))
                .collect(Collectors.toList());
    }

    public Optional<Reservation> findNextPendingReservationForBook(Long bookId) {
        // This is the advanced query. Let's break it down:
        return reservationMap.values()
                .stream() // 1. Start with all reservations.
                .filter(reservation -> reservation.getBookId().equals(bookId)) // 2. Find only those for the correct book.
                .filter(reservation -> reservation.getStatus() == ReservationStatus.PENDING) // 3. Of those, find only the ones that are still pending.
                .sorted(Comparator.comparing(Reservation::getReservationDate)) // 4. Sort the pending reservations by date, oldest first.
                .findFirst(); // 5. Get the very first one from the sorted list.
    }
}