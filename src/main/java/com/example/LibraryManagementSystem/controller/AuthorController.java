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

import com.example.LibraryManagementSystem.dto.Author;
import com.example.LibraryManagementSystem.service.AuthorService;
import com.example.LibraryManagementSystem.structure.ResponseStructure;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/authors")
public class AuthorController {

    @Autowired
    AuthorService authorService;

    @PostMapping
    public ResponseEntity<ResponseStructure<Author>> createAuthor(@Valid @RequestBody Author author) {
        return authorService.saveAuthor(author);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseStructure<Author>> getAuthorById(@PathVariable int id) {
        return authorService.getAuthorById(id);
    }

    @GetMapping
    public ResponseEntity<ResponseStructure<List<Author>>> getAllAuthors() {
        return authorService.getAllAuthors();
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResponseStructure<Author>> updateAuthor(@PathVariable int id, @Valid @RequestBody Author author) {
        return authorService.updateAuthor(id, author);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseStructure<String>> deleteAuthor(@PathVariable int id) {
        return authorService.deleteAuthor(id);
    }
}
