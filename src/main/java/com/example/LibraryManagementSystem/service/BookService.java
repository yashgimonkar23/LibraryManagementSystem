package com.example.LibraryManagementSystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.LibraryManagementSystem.dao.AuthorDao;
import com.example.LibraryManagementSystem.dao.BookDao;
import com.example.LibraryManagementSystem.dao.CategoryDao;
import com.example.LibraryManagementSystem.dao.UserDao;
import com.example.LibraryManagementSystem.dto.Author;
import com.example.LibraryManagementSystem.dto.Book;
import com.example.LibraryManagementSystem.dto.Category;
import com.example.LibraryManagementSystem.dto.User;
import com.example.LibraryManagementSystem.exception.ResourceNotFoundException;
import com.example.LibraryManagementSystem.structure.ResponseStructure;

@Service
public class BookService {

    @Autowired
    BookDao bookDao;

    @Autowired
    AuthorDao authorDao;

    @Autowired
    CategoryDao categoryDao;

    @Autowired
    UserDao userDao;

    public ResponseEntity<ResponseStructure<Book>> saveBook(int authorId, Book book) {
        Author author = authorDao.findById(authorId)
            .orElseThrow(() -> new ResourceNotFoundException("Author not found with id: " + authorId));
        book.setAuthor(author);
        Book saved = bookDao.saveBook(book);
        ResponseStructure<Book> rs = new ResponseStructure<>();
        rs.setStatusCode(HttpStatus.CREATED.value());
        rs.setMessage("Book created successfully");
        rs.setData(saved);
        return ResponseEntity.status(HttpStatus.CREATED).body(rs);
    }

    public ResponseEntity<ResponseStructure<Book>> getBookById(int id) {
        Book book = bookDao.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));
        ResponseStructure<Book> rs = new ResponseStructure<>();
        rs.setStatusCode(HttpStatus.OK.value());
        rs.setMessage("Book fetched successfully");
        rs.setData(book);
        return ResponseEntity.ok(rs);
    }

    public ResponseEntity<ResponseStructure<List<Book>>> getAllBooks() {
        List<Book> books = bookDao.findAll();
        ResponseStructure<List<Book>> rs = new ResponseStructure<>();
        rs.setStatusCode(HttpStatus.OK.value());
        rs.setMessage("All books fetched successfully");
        rs.setData(books);
        return ResponseEntity.ok(rs);
    }

    public ResponseEntity<ResponseStructure<Book>> updateBook(int id, Book updatedBook) {
        Book existing = bookDao.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));
        existing.setBookName(updatedBook.getBookName());
        if (updatedBook.getAuthor() != null) {
            existing.setAuthor(updatedBook.getAuthor());
        }
        Book saved = bookDao.updateBook(existing);
        ResponseStructure<Book> rs = new ResponseStructure<>();
        rs.setStatusCode(HttpStatus.OK.value());
        rs.setMessage("Book updated successfully");
        rs.setData(saved);
        return ResponseEntity.ok(rs);
    }

    public ResponseEntity<ResponseStructure<String>> deleteBook(int id) {
        bookDao.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));
        bookDao.deleteBook(id);
        ResponseStructure<String> rs = new ResponseStructure<>();
        rs.setStatusCode(HttpStatus.OK.value());
        rs.setMessage("Book deleted successfully");
        rs.setData("Book with id " + id + " has been deleted");
        return ResponseEntity.ok(rs);
    }

    public ResponseEntity<ResponseStructure<Book>> assignCategoryToBook(int bookId, int categoryId) {
        Book book = bookDao.findById(bookId)
            .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + bookId));
        Category category = categoryDao.findById(categoryId)
            .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + categoryId));
        book.getCategories().add(category);
        Book saved = bookDao.updateBook(book);
        ResponseStructure<Book> rs = new ResponseStructure<>();
        rs.setStatusCode(HttpStatus.OK.value());
        rs.setMessage("Category assigned to book successfully");
        rs.setData(saved);
        return ResponseEntity.ok(rs);
    }

    public ResponseEntity<ResponseStructure<Book>> borrowBook(int bookId, int userId) {
        Book book = bookDao.findById(bookId)
            .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + bookId));
        if (book.getBorrowedBy() != null) {
            ResponseStructure<Book> rs = new ResponseStructure<>();
            rs.setStatusCode(HttpStatus.CONFLICT.value());
            rs.setMessage("Book is already borrowed");
            rs.setData(book);
            return ResponseEntity.status(HttpStatus.CONFLICT).body(rs);
        }
        User user = userDao.findById(userId)
            .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));
        book.setBorrowedBy(user);
        Book saved = bookDao.updateBook(book);
        ResponseStructure<Book> rs = new ResponseStructure<>();
        rs.setStatusCode(HttpStatus.OK.value());
        rs.setMessage("Book borrowed successfully");
        rs.setData(saved);
        return ResponseEntity.ok(rs);
    }

    public ResponseEntity<ResponseStructure<Book>> returnBook(int bookId) {
        Book book = bookDao.findById(bookId)
            .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + bookId));
        if (book.getBorrowedBy() == null) {
            ResponseStructure<Book> rs = new ResponseStructure<>();
            rs.setStatusCode(HttpStatus.BAD_REQUEST.value());
            rs.setMessage("Book is not currently borrowed");
            rs.setData(book);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(rs);
        }
        book.setBorrowedBy(null);
        Book saved = bookDao.updateBook(book);
        ResponseStructure<Book> rs = new ResponseStructure<>();
        rs.setStatusCode(HttpStatus.OK.value());
        rs.setMessage("Book returned successfully");
        rs.setData(saved);
        return ResponseEntity.ok(rs);
    }
}
