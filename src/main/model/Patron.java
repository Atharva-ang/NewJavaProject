package main.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Patron extends User implements IBorrowable {
    private final String membershipId;
    private final int maxAllowed;
    private final List<String> borrowHistory = new ArrayList<>();

    public Patron(String name, String email, String membershipId, int maxAllowed) {
        super(name, email);
        this.membershipId = membershipId;
        this.maxAllowed = maxAllowed;
    }

    @Override
    public synchronized void borrowCopy(BookCopy bookCopy) {
        if (getBorrowedCopies().size() >= maxAllowed) {
            System.out.println("BORROW FAILED: Patron '" + getName() + "' has reached the borrow limit of " + maxAllowed + ".");
            return;
        }
        if (bookCopy.getStatus() == BookStatus.AVAILABLE) {
            bookCopy.markBorrowed();
            addBorrowedCopy(bookCopy);
            this.borrowHistory.add(bookCopy.getBarcode()); // Use barcode for history
            System.out.println("BORROW SUCCESS: Patron '" + getName() + "' borrowed '" + bookCopy.getBook().getTitle() + "'.");
        } else {
            System.out.println("BORROW FAILED: Copy of '" + bookCopy.getBook().getTitle() + "' is not available.");
        }
    }

    @Override
    public synchronized void returnCopy(BookCopy bookCopy) {
        if (getBorrowedCopies().contains(bookCopy)) {
            bookCopy.markReturned();
            removeBorrowedCopy(bookCopy);
            System.out.println("RETURN SUCCESS: Patron '" + getName() + "' returned '" + bookCopy.getBook().getTitle() + "'.");
        } else {
            System.out.println("RETURN FAILED: Patron '" + getName() + "' did not borrow this copy.");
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