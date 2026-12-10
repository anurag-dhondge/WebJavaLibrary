package com.example.library.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import com.example.library.model.BookCategory;
import com.example.library.model.BookStatus;

public record BookRequest(
        String title,
        String author,
        BigDecimal price,
        BookCategory category,
        LocalDate publishedDate,
        BookStatus status,
        Long publisherId
) {}