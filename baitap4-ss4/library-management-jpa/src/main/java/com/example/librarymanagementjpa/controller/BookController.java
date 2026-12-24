package com.example.librarymanagementjpa.controller;

import com.example.librarymanagementjpa.dto.BookRequest;
import com.example.librarymanagementjpa.entity.Book;
import com.example.librarymanagementjpa.service.BookService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    // API tạo sách
    @PostMapping
    public Book createBook(@RequestBody BookRequest request) {
        return bookService.createBook(request);
    }

    // API lấy danh sách sách
    @GetMapping
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    // API lấy chi tiết sách theo ID
    @GetMapping("/{id}")
    public Book getBookById(@PathVariable Long id) {
        return bookService.getBookById(id);
    }
}