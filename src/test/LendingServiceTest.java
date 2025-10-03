package test;

import main.model.Book;
import main.model.BookCopy;
import main.model.BookStatus;
import main.model.Patron;
import main.repository.BookCopyRepository;
import main.repository.BookRepository;
import main.repository.LoanRepository;
import main.repository.PatronRepository;
import main.service.LendingService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class LendingServiceTest {
    private LendingService lendingService;
    private BookRepository bookRepository;
    private PatronRepository patronRepository;
    private BookCopyRepository bookCopyRepository;
    private LoanRepository loanRepository;

    @BeforeEach
    public void setup() {
        patronRepository = new PatronRepository();
        bookRepository = new BookRepository();
        bookCopyRepository = new BookCopyRepository();
        loanRepository = new LoanRepository();
        lendingService = new LendingService(patronRepository, bookCopyRepository, loanRepository);
    }

    @Test
    void checkoutBook_shouldSucceed_whenCopyIsAvailable() {
        Book book1 = new Book("Do Do Dora", "Dora & Diego", "4256");
        Patron patron5 = new Patron("Rahul", "gandivdhariarjuna@gmail.com", "MEM - 005", 6);
        BookCopy bookCopy1 = new BookCopy(book1, "789642165");
        patronRepository.save(patron5);
        bookCopyRepository.save(bookCopy1);
        lendingService.checkoutBook(patron5.getId(), "789642165");


        //Test, Validation and result in the house babyyyyy
        assertEquals(BookStatus.BORROWED, bookCopy1.getStatus());
        assertEquals(1, patron5.getBorrowedCopies().size());
        assertEquals(1, loanRepository.findAll().size());
    }

    @Test
    void checkoutBook_shouldFail_whenCopyIsBorrowed() {
        Book book2 = new Book("Do Do Dora", "Dora & Diego", "4256");
        Patron patron6 = new Patron("Rahul", "gandivdhariarjuna@gmail.com", "MEM - 005", 6);
        BookCopy bookCopy1 = new BookCopy(book2, "789642165");
        patronRepository.save(patron6);
        bookCopy1.markBorrowed();
        bookCopyRepository.save(bookCopy1);

        lendingService.checkoutBook(patron6.getId(), "789642165");

        assertTrue(patron6.getBorrowedCopies().isEmpty());
        assertEquals(0, loanRepository.findAll().size());

    }

    @Test
    void checkoutBook_shouldFail_whenPatronIsAtBorrowLimit(){
        Book book1 = new Book("Do Do Dora", "Dora & Diego", "4256");
        Book book2 = new Book("Do Do Dora", "Dora & Diego", "4256");
        Patron patron5 = new Patron("Rahul", "gandivdhariarjuna@gmail.com", "MEM - 005", 1);

        BookCopy bookCopy1 = new BookCopy(book1, "789642165");
        BookCopy bookCopy2 = new BookCopy(book1, "789642166");
        patronRepository.save(patron5);
        bookCopyRepository.save(bookCopy1);
        bookCopyRepository.save(bookCopy2);
        lendingService.checkoutBook(patron5.getId(), "789642165");
        System.out.println(patron5.getBorrowedCopies());
        lendingService.checkoutBook(patron5.getId(), "789642166");
        assertEquals(1, patron5.getBorrowedCopies().size(), "HE has only one book");
        assertEquals(1, loanRepository.findAll().size(), "HE has only one book");
        assertEquals(BookStatus.AVAILABLE, bookCopy2.getStatus());
    }
}
