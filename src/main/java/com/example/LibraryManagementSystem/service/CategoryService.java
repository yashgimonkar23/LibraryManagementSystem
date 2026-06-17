package com.example.LibraryManagementSystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.LibraryManagementSystem.dao.CategoryDao;
import com.example.LibraryManagementSystem.dto.Category;
import com.example.LibraryManagementSystem.exception.ResourceNotFoundException;
import com.example.LibraryManagementSystem.structure.ResponseStructure;

@Service
public class CategoryService {

    @Autowired
    CategoryDao categoryDao;

    public ResponseEntity<ResponseStructure<Category>> saveCategory(Category category) {
        Category saved = categoryDao.saveCategory(category);
        ResponseStructure<Category> rs = new ResponseStructure<>();
        rs.setStatusCode(HttpStatus.CREATED.value());
        rs.setMessage("Category created successfully");
        rs.setData(saved);
        return ResponseEntity.status(HttpStatus.CREATED).body(rs);
    }

    public ResponseEntity<ResponseStructure<Category>> getCategoryById(int id) {
        Category category = categoryDao.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));
        ResponseStructure<Category> rs = new ResponseStructure<>();
        rs.setStatusCode(HttpStatus.OK.value());
        rs.setMessage("Category fetched successfully");
        rs.setData(category);
        return ResponseEntity.ok(rs);
    }

    public ResponseEntity<ResponseStructure<List<Category>>> getAllCategories() {
        List<Category> categories = categoryDao.findAll();
        ResponseStructure<List<Category>> rs = new ResponseStructure<>();
        rs.setStatusCode(HttpStatus.OK.value());
        rs.setMessage("All categories fetched successfully");
        rs.setData(categories);
        return ResponseEntity.ok(rs);
    }

    public ResponseEntity<ResponseStructure<Category>> updateCategory(int id, Category updatedCategory) {
        Category existing = categoryDao.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));
        existing.setCategoryName(updatedCategory.getCategoryName());
        Category saved = categoryDao.updateCategory(existing);
        ResponseStructure<Category> rs = new ResponseStructure<>();
        rs.setStatusCode(HttpStatus.OK.value());
        rs.setMessage("Category updated successfully");
        rs.setData(saved);
        return ResponseEntity.ok(rs);
    }

    public ResponseEntity<ResponseStructure<String>> deleteCategory(int id) {
        categoryDao.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));
        categoryDao.deleteCategory(id);
        ResponseStructure<String> rs = new ResponseStructure<>();
        rs.setStatusCode(HttpStatus.OK.value());
        rs.setMessage("Category deleted successfully");
        rs.setData("Category with id " + id + " has been deleted");
        return ResponseEntity.ok(rs);
    }
}
