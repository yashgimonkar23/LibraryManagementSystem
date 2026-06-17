package com.example.LibraryManagementSystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.LibraryManagementSystem.dao.AuthorDao;
import com.example.LibraryManagementSystem.dto.Author;
import com.example.LibraryManagementSystem.exception.ResourceNotFoundException;
import com.example.LibraryManagementSystem.structure.ResponseStructure;

@Service
public class AuthorService {

    @Autowired
    AuthorDao authorDao;

    public ResponseEntity<ResponseStructure<Author>> saveAuthor(Author author) {
        Author saved = authorDao.saveAuthor(author);
        ResponseStructure<Author> rs = new ResponseStructure<>();
        rs.setStatusCode(HttpStatus.CREATED.value());
        rs.setMessage("Author created successfully");
        rs.setData(saved);
        return ResponseEntity.status(HttpStatus.CREATED).body(rs);
    }

    public ResponseEntity<ResponseStructure<Author>> getAuthorById(int id) {
        Author author = authorDao.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Author not found with id: " + id));
        ResponseStructure<Author> rs = new ResponseStructure<>();
        rs.setStatusCode(HttpStatus.OK.value());
        rs.setMessage("Author fetched successfully");
        rs.setData(author);
        return ResponseEntity.ok(rs);
    }

    public ResponseEntity<ResponseStructure<List<Author>>> getAllAuthors() {
        List<Author> authors = authorDao.findAll();
        ResponseStructure<List<Author>> rs = new ResponseStructure<>();
        rs.setStatusCode(HttpStatus.OK.value());
        rs.setMessage("All authors fetched successfully");
        rs.setData(authors);
        return ResponseEntity.ok(rs);
    }

    public ResponseEntity<ResponseStructure<Author>> updateAuthor(int id, Author updatedAuthor) {
        Author existing = authorDao.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Author not found with id: " + id));
        existing.setAuthorName(updatedAuthor.getAuthorName());
        Author saved = authorDao.updateAuthor(existing);
        ResponseStructure<Author> rs = new ResponseStructure<>();
        rs.setStatusCode(HttpStatus.OK.value());
        rs.setMessage("Author updated successfully");
        rs.setData(saved);
        return ResponseEntity.ok(rs);
    }

    public ResponseEntity<ResponseStructure<String>> deleteAuthor(int id) {
        authorDao.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Author not found with id: " + id));
        authorDao.deleteAuthor(id);
        ResponseStructure<String> rs = new ResponseStructure<>();
        rs.setStatusCode(HttpStatus.OK.value());
        rs.setMessage("Author deleted successfully");
        rs.setData("Author with id " + id + " has been deleted");
        return ResponseEntity.ok(rs);
    }
}
