package com.example.LibraryManagementSystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.LibraryManagementSystem.dao.UserDao;
import com.example.LibraryManagementSystem.dto.User;
import com.example.LibraryManagementSystem.exception.ResourceNotFoundException;
import com.example.LibraryManagementSystem.structure.ResponseStructure;

@Service
public class UserService {

    @Autowired
    UserDao userDao;

    public ResponseEntity<ResponseStructure<User>> saveUser(User user) {
        User saved = userDao.saveUser(user);
        ResponseStructure<User> rs = new ResponseStructure<>();
        rs.setStatusCode(HttpStatus.CREATED.value());
        rs.setMessage("User created successfully");
        rs.setData(saved);
        return ResponseEntity.status(HttpStatus.CREATED).body(rs);
    }

    public ResponseEntity<ResponseStructure<User>> getUserById(int id) {
        User user = userDao.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
        ResponseStructure<User> rs = new ResponseStructure<>();
        rs.setStatusCode(HttpStatus.OK.value());
        rs.setMessage("User fetched successfully");
        rs.setData(user);
        return ResponseEntity.ok(rs);
    }

    public ResponseEntity<ResponseStructure<List<User>>> getAllUsers() {
        List<User> users = userDao.findAll();
        ResponseStructure<List<User>> rs = new ResponseStructure<>();
        rs.setStatusCode(HttpStatus.OK.value());
        rs.setMessage("All users fetched successfully");
        rs.setData(users);
        return ResponseEntity.ok(rs);
    }

    public ResponseEntity<ResponseStructure<User>> updateUser(int id, User updatedUser) {
        User existing = userDao.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
        existing.setUserName(updatedUser.getUserName());
        if (updatedUser.getProfile() != null) {
            existing.setProfile(updatedUser.getProfile());
        }
        User saved = userDao.updateUser(existing);
        ResponseStructure<User> rs = new ResponseStructure<>();
        rs.setStatusCode(HttpStatus.OK.value());
        rs.setMessage("User updated successfully");
        rs.setData(saved);
        return ResponseEntity.ok(rs);
    }

    public ResponseEntity<ResponseStructure<String>> deleteUser(int id) {
        userDao.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
        userDao.deleteUser(id);
        ResponseStructure<String> rs = new ResponseStructure<>();
        rs.setStatusCode(HttpStatus.OK.value());
        rs.setMessage("User deleted successfully");
        rs.setData("User with id " + id + " has been deleted");
        return ResponseEntity.ok(rs);
    }
}
