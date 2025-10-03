// In package: com.yourname.library.main.service
package main.service;

import main.model.Book;
import main.repository.BookRepository;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class SearchService {
    private final BookRepository bookRepository;

    public SearchService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    /**
     * Searches for books where the title contains the given query string. Case-insensitive.
     * @param titleQuery The string to search for in book titles.
     * @return A list of matching books.
     */
    public List<Book> searchByTitle(String titleQuery) {
        // Step 1: Get all the books from the main.repository.
        return bookRepository.findAll()
                .stream() // Step 2: Create a "stream" of books to process.
                .filter(book -> book.getTitle().toLowerCase().contains(titleQuery.toLowerCase())) // Step 3: Filter the stream.
                .collect(Collectors.toList()); // Step 4: Collect the results back into a List.
    }

    /**
     * Searches for books by a specific author. Case-insensitive.
     */
    public List<Book> searchByAuthor(String authorQuery) {
        return bookRepository.findAll()
                .stream()
                .filter(book -> book.getAuthor().toLowerCase().contains(authorQuery.toLowerCase()))
                .collect(Collectors.toList());
    }

    /**
     * Finds a book by its exact ISBN.
     */
    public Optional<Book> searchByIsbn(String isbn) {
        // For an exact match, this is more efficient.
        return bookRepository.findAll()
                .stream()
                .filter(book -> book.getIsbn().equals(isbn))
                .findFirst(); // .findFirst() returns an Optional, as there should only be one.
    }
}