package com.example.library.controller;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.example.library.dto.BookRequest;
import com.example.library.model.Book;
import com.example.library.model.BookCategory;
import com.example.library.model.Publisher;
import com.example.library.service.LibraryService;

@RestController
@RequestMapping("/api")
public class LibraryController {

    private final LibraryService libraryService;

    public LibraryController(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    // 1) GET - List all publishers by country
    @GetMapping("/publishers")
    public ResponseEntity<List<Publisher>> getPublishersByCountry(@RequestParam String country) {
        return ResponseEntity.ok(libraryService.getPublishersByCountry(country));
    }

    // 2) POST - Add a new book
    @PostMapping("/books")
    public ResponseEntity<Book> addBook(@RequestBody BookRequest request) {
        Book created = libraryService.addBook(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // 3) GET - List all available books by category
    @GetMapping("/books/available")
    public ResponseEntity<List<Book>> getAvailableBooksByCategory(@RequestParam BookCategory category) {
        return ResponseEntity.ok(libraryService.getAvailableBooksByCategory(category));
    }

    // 4) DELETE - Delete all out-of-stock books of a specific publisher
    @DeleteMapping("/publishers/{publisherId}/books/out-of-stock")
    public ResponseEntity deleteOutOfStockBooks(@PathVariable Long publisherId) {
        long deletedCount = libraryService.deleteOutOfStockBooksByPublisher(publisherId);
        return ResponseEntity.ok(Map.of(
                "publisherId", publisherId,
                "deletedOutOfStockBooks", deletedCount
        ));
    }

    // 5) PUT / PATCH - Update book price by publisher and book title
    @PutMapping("/publishers/{publisherId}/books/price")
    @PatchMapping("/publishers/{publisherId}/books/price")
    public ResponseEntity<Book> updateBookPrice(
            @PathVariable Long publisherId,
            @RequestParam String title,
            @RequestParam BigDecimal price) {
        return ResponseEntity.ok(libraryService.updateBookPrice(publisherId, title, price));
    }
}