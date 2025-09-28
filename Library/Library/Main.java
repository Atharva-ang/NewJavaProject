package Library;

import demo.DataInitializer;
import model.Book;
import model.BookCopy;
import model.Patron;
import repository.BookCopyRepository;
import repository.BookRepository;
import repository.PatronRepository;
import service.LendingService;
import service.SearchService;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("----- COSMIC SOURCE OF KNOWLEDGE -----");

        //set up the repository

        BookRepository bookRepository = new BookRepository();
        PatronRepository patronRepository = new PatronRepository();
        BookCopyRepository bookCopyRepository = new BookCopyRepository();

        //set up the service and requesting required repositories
        LendingService lendingService = new LendingService(patronRepository, bookCopyRepository);
        SearchService searchService = new SearchService(bookRepository);

        DataInitializer.loadInitialData(bookRepository, bookCopyRepository, patronRepository);
        System.out.println("Book Data Load Complete");

        System .out.println("Simulation - 1 ");
        Patron krish = patronRepository.findById(1L).get();
        Patron alice = patronRepository.findById(2L).get();
        BookCopy hobbitCopy1 = bookCopyRepository.findByBarcode("BC-001").get();
        BookCopy hobbitCopy2 = bookCopyRepository.findByBarcode("BC-002").get();

        lendingService.checkoutBook(alice.getId(),  hobbitCopy1.getBarcode());

        String searchQuery = "hobbit";
        List<Book> searchResults = searchService.searchByTitle(searchQuery);
        System .out.println("Checking books with the similar title... ");

        if(searchResults.isEmpty()){
            System .out.println("No books with the title found");
        }else{
            searchResults.forEach(book -> System.out.println("Found: " + book.getTitle()));
        }

        System .out.println("Simulation Complete");


    }
}