package com.example.LibraryManagementSystem.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.LibraryManagementSystem.dto.Category;
import com.example.LibraryManagementSystem.repository.CategoryRepository;

@Component
public class CategoryDao {

    @Autowired
    CategoryRepository categoryRepo;

    public Category saveCategory(Category category) {
        return categoryRepo.save(category);
    }

    public Optional<Category> findById(int id) {
        return categoryRepo.findById(id);
    }

    public List<Category> findAll() {
        return categoryRepo.findAll();
    }

    public Category updateCategory(Category category) {
        return categoryRepo.save(category);
    }

    public void deleteCategory(int id) {
        categoryRepo.deleteById(id);
    }
}
