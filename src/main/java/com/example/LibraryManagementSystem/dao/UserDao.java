package com.example.LibraryManagementSystem.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.LibraryManagementSystem.dto.User;
import com.example.LibraryManagementSystem.repository.UserRepository;

@Component
public class UserDao {

    @Autowired
    UserRepository userRepo;

    public User saveUser(User user) {
        return userRepo.save(user);
    }

    public Optional<User> findById(int id) {
        return userRepo.findById(id);
    }

    public List<User> findAll() {
        return userRepo.findAll();
    }

    public User updateUser(User user) {
        return userRepo.save(user);
    }

    public void deleteUser(int id) {
        userRepo.deleteById(id);
    }
}
