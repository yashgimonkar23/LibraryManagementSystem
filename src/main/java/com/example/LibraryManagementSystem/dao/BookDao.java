package com.example.LibraryManagementSystem.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.LibraryManagementSystem.dto.Book;
import com.example.LibraryManagementSystem.repository.BookRepository;

@Component
public class BookDao {

    @Autowired
    BookRepository bookRepo;

    public Book saveBook(Book book) {
        return bookRepo.save(book);
    }

    public Optional<Book> findById(int id) {
        return bookRepo.findById(id);
    }

    public List<Book> findAll() {
        return bookRepo.findAll();
    }

    public Book updateBook(Book book) {
        return bookRepo.save(book);
    }

    public void deleteBook(int id) {
        bookRepo.deleteById(id);
    }
}
