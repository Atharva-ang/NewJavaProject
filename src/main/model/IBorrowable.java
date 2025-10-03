package main.model;

public interface IBorrowable {
    boolean borrowCopy(BookCopy bookCopy); // <--- Parameter is BookCopy
    void returnCopy(BookCopy bookCopy); // <--- Parameter is BookCopy
}
