package com.example.library.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.library.model.Publisher;

public interface PublisherRepository extends JpaRepository<Publisher, Long> {
    List<Publisher> findByCountryIgnoreCase(String country);
}