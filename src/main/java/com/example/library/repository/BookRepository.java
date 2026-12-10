package com.example.library.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.library.model.Book;
import com.example.library.model.BookCategory;
import com.example.library.model.BookStatus;

public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByCategoryAndStatus(BookCategory category, BookStatus status);
    List<Book> findByPublisherIdAndStatus(Long publisherId, BookStatus status);
    Optional<Book> findByPublisherIdAndTitleIgnoreCase(Long publisherId, String title);
}
