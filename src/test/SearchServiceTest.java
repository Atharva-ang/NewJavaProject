package test;

import main.service.SearchService;
import main.model.Book;
import main.repository.BookRepository;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class SearchServiceTest {

    @Test
    void searchByTitle_shouldReturnMatchingBooks_whenTitleExists() {
        // 1. ARRANGE: Set up a miniature, controlled universe for this one test.
        BookRepository bookRepository = new BookRepository();
        SearchService searchService = new SearchService(bookRepository);

        // Create some sample data that only exists for this test
        Book book1 = new Book("Dune", "Frank Herbert", "123");
        Book book2 = new Book("Neuromancer", "William Gibson", "456");
        Book book3 = new Book("Dune Messiah", "Frank Herbert", "789");

        bookRepository.save(book1);
        bookRepository.save(book2);
        bookRepository.save(book3);

        // 2. ACT: Perform the single action we want to test.
        List<Book> results = searchService.searchByTitle("Dune");

        // 3. ASSERT: Verify that the outcome of the action is exactly what we expected.
        assertNotNull(results, "The result list should not be null.");
        assertEquals(2, results.size(), "There should be exactly two books with 'Dune' in the title.");
    }
    @Test
    void searchByTitle_shouldNotReturnMatchingBooks_ok(){
        BookRepository bookRepository = new BookRepository();
        SearchService searchService = new SearchService(bookRepository);

        Book book1 = new Book("Dune", "Frank Herbert", "123");
        Book book2 = new Book("Neuromancer", "William Gibson", "456");
        Book book3 = new Book("Dune Messiah", "Frank Herbert", "789");

        bookRepository.save(book1);
        bookRepository.save(book2);
        bookRepository.save(book3);

        // 2. ACT: Perform the single action we want to test.
        List<Book> results = searchService.searchByTitle("Zebra");

        // 3. ASSERT: Verify that the outcome of the action is exactly what we expected.
        assertNotNull(results, "The result list should be null.");
        assertTrue(results.isEmpty(), "There should be exactly two books with 'Dune' in the title.");

    }
}

