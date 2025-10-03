package main.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class User extends BaseEntity {
    // Correct Java naming convention: camelCase
    protected String name;
    protected String email;

    // The user's virtual bookshelf. This is ESSENTIAL.
    private final List<BookCopy> borrowedCopies = new ArrayList<>();

    protected User(String name, String email) {
        this.name = name; // Bug fixed
        this.email = email; // Bug fixed
    }

    // --- GETTERS ---
    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public List<BookCopy> getBorrowedCopies() {
        return Collections.unmodifiableList(borrowedCopies);
    }

    // --- PROTECTED METHODS FOR SUBCLASSES ---
    protected void addBorrowedCopy(BookCopy copy) {
        this.borrowedCopies.add(copy);
        touch();
    }

    protected void removeBorrowedCopy(BookCopy copy) {
        this.borrowedCopies.remove(copy);
        touch();
    }
}