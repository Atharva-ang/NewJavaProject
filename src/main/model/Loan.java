package main.model;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

public class Loan extends BaseEntity{
    private final Long patronId;
    private final String bookCopyBarcode;
    private final Instant checkoutDate;
    private Instant dueDate;
    private Instant returnDate;

    public Long getPatronId() {
        return patronId;
    }

    public String getBookCopyBarcode() {
        return bookCopyBarcode;
    }

    public Instant getCheckoutDate() {
        return checkoutDate;
    }

    public Instant getDueDate() {
        return dueDate;
    }

    public Instant getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(Instant returnDate){
        this.returnDate = returnDate;
        touch();
    }

    public Loan(Long patronId, String bookCopyBarcode, Instant checkoutDate) {
        this.patronId = patronId;
        this.bookCopyBarcode = bookCopyBarcode;
        this.checkoutDate = checkoutDate;
        this.dueDate = checkoutDate.plus(14, ChronoUnit.DAYS);
        this.returnDate = null;


    }
}
