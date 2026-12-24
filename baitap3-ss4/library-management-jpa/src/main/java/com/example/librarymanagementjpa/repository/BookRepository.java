package com.example.librarymanagementjpa.repository;

import com.example.librarymanagementjpa.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {
}