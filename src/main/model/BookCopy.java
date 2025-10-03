package main.model;

public class BookCopy extends BaseEntity {
    private final Book book; // Reference to the actual Book object
    private final String barcode;
    private BookStatus status;

    public BookCopy(Book book, String barcode) {
        this.book = book;
        this.barcode = barcode;
        this.status = BookStatus.AVAILABLE; // Always starts as available
    }

    // --- GETTERS ---
    public Book getBook() {
        return book;
    }

    public String getBarcode() {
        return barcode;
    }

    public BookStatus getStatus() {
        return status;
    }

    // --- STATE-CHANGING METHODS ---
    public void markBorrowed() {
        if (this.status == BookStatus.AVAILABLE) {
            this.status = BookStatus.BORROWED;
            touch();
        }
    }

    public void markReturned() {
        // Can be returned even if lost or reserved (by a librarian, for example)
        this.status = BookStatus.AVAILABLE;
        touch();
    }
}