package com.example.LibraryManagementSystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.LibraryManagementSystem.dto.Book;
import com.example.LibraryManagementSystem.service.BookService;
import com.example.LibraryManagementSystem.structure.ResponseStructure;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/books")
public class BookController {

    @Autowired
    BookService bookService;

    // POST /books/author/{authorId}
    @PostMapping("/author/{authorId}")
    public ResponseEntity<ResponseStructure<Book>> createBook(
            @PathVariable int authorId,
            @Valid @RequestBody Book book) {
        return bookService.saveBook(authorId, book);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseStructure<Book>> getBookById(@PathVariable int id) {
        return bookService.getBookById(id);
    }

    @GetMapping
    public ResponseEntity<ResponseStructure<List<Book>>> getAllBooks() {
        return bookService.getAllBooks();
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResponseStructure<Book>> updateBook(@PathVariable int id, @Valid @RequestBody Book book) {
        return bookService.updateBook(id, book);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseStructure<String>> deleteBook(@PathVariable int id) {
        return bookService.deleteBook(id);
    }

    // PUT /books/{bookId}/category/{categoryId}
    @PutMapping("/{bookId}/category/{categoryId}")
    public ResponseEntity<ResponseStructure<Book>> assignCategory(
            @PathVariable int bookId,
            @PathVariable int categoryId) {
        return bookService.assignCategoryToBook(bookId, categoryId);
    }

    // PUT /books/{bookId}/borrow/{userId}
    @PutMapping("/{bookId}/borrow/{userId}")
    public ResponseEntity<ResponseStructure<Book>> borrowBook(
            @PathVariable int bookId,
            @PathVariable int userId) {
        return bookService.borrowBook(bookId, userId);
    }

    // PUT /books/{bookId}/return
    @PutMapping("/{bookId}/return")
    public ResponseEntity<ResponseStructure<Book>> returnBook(@PathVariable int bookId) {
        return bookService.returnBook(bookId);
    }
}
