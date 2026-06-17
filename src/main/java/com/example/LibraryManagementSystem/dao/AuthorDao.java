package com.example.LibraryManagementSystem.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.LibraryManagementSystem.dto.Author;
import com.example.LibraryManagementSystem.repository.AuthorRepository;

@Component
public class AuthorDao {

    @Autowired
    AuthorRepository authorRepo;

    public Author saveAuthor(Author author) {
        return authorRepo.save(author);
    }

    public Optional<Author> findById(int id) {
        return authorRepo.findById(id);
    }

    public List<Author> findAll() {
        return authorRepo.findAll();
    }

    public Author updateAuthor(Author author) {
        return authorRepo.save(author);
    }

    public void deleteAuthor(int id) {
        authorRepo.deleteById(id);
    }
}
