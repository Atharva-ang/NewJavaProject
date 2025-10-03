package main.model;

public interface IBorrowable {
    void borrowCopy(BookCopy bookCopy); // <--- Parameter is BookCopy
    void returnCopy(BookCopy bookCopy); // <--- Parameter is BookCopy
}
