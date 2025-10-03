package main.model;

import java.time.Instant;

public class Reservation extends BaseEntity {
    private Long patronId;
    private Long bookId;
    private Instant reservationDate;
    private ReservationStatus status;

    public Reservation(Long patronId, Long bookId) {
        this.patronId = patronId;
        this.bookId = bookId;
        this.reservationDate = Instant.now();
        this.status = ReservationStatus.PENDING;
    }

    public Long getPatronId() {
        return patronId;
    }

    public Long getBookId() {
        return bookId;
    }

    public Instant getReservationDate() {
        return reservationDate;
    }

    public ReservationStatus getStatus() {
        return status;
    }

    public void setStatus(ReservationStatus status) {
        this.status = status;
    }
}
