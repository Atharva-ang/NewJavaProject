package main.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Patron extends User implements IBorrowable {
    private static final Logger logger = LoggerFactory.getLogger(Patron.class);
    private final String membershipId;
    private final int maxAllowed;
    private final List<String> borrowHistory = new ArrayList<>();

    public Patron(String name, String email, String membershipId, int maxAllowed) {
        super(name, email);
        this.membershipId = membershipId;
        this.maxAllowed = maxAllowed;
    }

    @Override
    public synchronized boolean borrowCopy(BookCopy bookCopy) {
        if (getBorrowedCopies().size() >= maxAllowed) {
            logger.error("BORROW FAILED: Patron '" + getName() + "' has reached the borrow limit of " + maxAllowed + ".");
            return false;
        }
        if (bookCopy.getStatus() == BookStatus.AVAILABLE) {
            bookCopy.markBorrowed();
            addBorrowedCopy(bookCopy);
            this.borrowHistory.add(bookCopy.getBarcode()); // Use barcode for history
            logger.info("BORROW SUCCESS: Patron '" + getName() + "' borrowed '" + bookCopy.getBook().getTitle() + "'.");
            return true;
        } else {
            logger.error("BORROW FAILED: Copy of '" + bookCopy.getBook().getTitle() + "' is not available.");
            return false;
        }
    }

    @Override
    public synchronized void returnCopy(BookCopy bookCopy) {
        if (getBorrowedCopies().contains(bookCopy)) {
            bookCopy.markReturned();
            removeBorrowedCopy(bookCopy);
            logger.info("RETURN SUCCESS: Patron '" + getName() + "' returned '" + bookCopy.getBook().getTitle() + "'.");
        } else {
            logger.error("RETURN FAILED: Patron '" + getName() + "' did not borrow this copy.");
        }
    }

    // --- GETTERS for Patron-specific fields ---
    public String getMembershipId() {
        return membershipId;
    }

    public int getMaxAllowed() {
        return maxAllowed;
    }

    public List<String> getBorrowHistory() {
        return Collections.unmodifiableList(borrowHistory);
    }
}