package main.demo;

import main.model.Book;
import main.model.BookCopy;
import main.model.Patron;
import main.repository.BookCopyRepository;
import main.repository.BookRepository;
import main.repository.PatronRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DataInitializer {
    public static final Logger logger = LoggerFactory.getLogger(DataInitializer.class);
    public static void loadInitialData(BookRepository bookRepository, BookCopyRepository bookCopyRepository,  PatronRepository patronRepository) {
        logger.info("Loading Book Data...");

        Book book1 = new Book("The Hobbit", "J.R.R. Tolkien", "978-0-345-33968-3");
        Book book2 = new Book("Dune", "Frank Herbert", "978-0-441-01359-3");
        bookRepository.save(book1);
        bookRepository.save(book2);

        BookCopy copy1 = new BookCopy(book1, "BC-001");
        BookCopy copy2 = new BookCopy(book1, "BC-002");
        BookCopy copy3 = new BookCopy(book2, "BC-003");
        bookCopyRepository.save(copy1);
        bookCopyRepository.save(copy2);
        bookCopyRepository.save(copy3);

        //Now for patrons
        Patron patron1 = new Patron("Krish", "krishna@gmail.com", "MEM-001", 5);
        Patron patron2 = new Patron("Alice", "alice@example.com", "MEM-002", 5);
        Patron patron3 = new Patron("Bob", "bob@example.com", "MEM-003", 5);
        patronRepository.save(patron1);
        patronRepository.save(patron2);
        patronRepository.save(patron3);

        logger.info("Book Data Load Complete");

    }
}
