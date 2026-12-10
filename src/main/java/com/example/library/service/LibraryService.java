package com.example.library.service;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.library.dto.BookRequest;
import com.example.library.exception.ResourceNotFoundException;
import com.example.library.model.Book;
import com.example.library.model.BookCategory;
import com.example.library.model.BookStatus;
import com.example.library.model.Publisher;
import com.example.library.repository.BookRepository;
import com.example.library.repository.PublisherRepository;

@Service
public class LibraryService {

    private final PublisherRepository publisherRepository;
    private final BookRepository bookRepository;

    public LibraryService(PublisherRepository publisherRepository, BookRepository bookRepository) {
        this.publisherRepository = publisherRepository;
        this.bookRepository = bookRepository;
    }

    // 1) List all publishers by country
    public List<Publisher> getPublishersByCountry(String country) {
        List<Publisher> publishers = publisherRepository.findByCountryIgnoreCase(country);
        if (publishers.isEmpty()) {
            throw new ResourceNotFoundException("No publishers found for country: " + country);
        }
        return publishers;
    }

    // 2) Add a new book
    @Transactional
    public Book addBook(BookRequest request) {
        validateBookRequest(request);
        Publisher publisher = publisherRepository.findById(request.publisherId())
                .orElseThrow(() -> new ResourceNotFoundException("Publisher not found with id: " + request.publisherId()));

        Book book = new Book();
        book.setTitle(request.title().trim());
        book.setAuthor(request.author().trim());
        book.setPrice(request.price());
        book.setCategory(request.category());
        book.setPublishedDate(request.publishedDate());
        book.setStatus(request.status());
        book.setPublisher(publisher);

        return bookRepository.save(book);
    }

    // 3) List all available books by category
    public List<Book> getAvailableBooksByCategory(BookCategory category) {
        return bookRepository.findByCategoryAndStatus(category, BookStatus.AVAILABLE);
    }

    // 4) Delete all out-of-stock books of a specific publisher
    @Transactional
    public long deleteOutOfStockBooksByPublisher(Long publisherId) {
        if (!publisherRepository.existsById(publisherId)) {
            throw new ResourceNotFoundException("Publisher not found with id: " + publisherId);
        }
        List<Book> outOfStockBooks = bookRepository.findByPublisherIdAndStatus(publisherId, BookStatus.OUT_OF_STOCK);
        long count = outOfStockBooks.size();
        bookRepository.deleteAll(outOfStockBooks);
        return count;
    }

    // 5) Update book price by publisher and book title
    @Transactional
    public Book updateBookPrice(Long publisherId, String title, BigDecimal newPrice) {
        if (newPrice == null || newPrice.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Price must be greater than zero.");
        }
        if (!publisherRepository.existsById(publisherId)) {
            throw new ResourceNotFoundException("Publisher not found with id: " + publisherId);
        }
        Book book = bookRepository.findByPublisherIdAndTitleIgnoreCase(publisherId, title)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Book '" + title + "' not found for publisher id: " + publisherId));
        book.setPrice(newPrice);
        return bookRepository.save(book);
    }

    private void validateBookRequest(BookRequest request) {
        if (request == null
                || request.title() == null || request.title().isBlank()
                || request.author() == null || request.author().isBlank()
                || request.price() == null || request.price().compareTo(BigDecimal.ZERO) <= 0
                || request.category() == null
                || request.publishedDate() == null
                || request.status() == null
                || request.publisherId() == null) {
            throw new IllegalArgumentException("All book fields (title, author, price, category, publishedDate, status, publisherId) are required and must be valid.");
        }
    }
}