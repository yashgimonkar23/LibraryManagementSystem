package com.example.LibraryManagementSystem.controller;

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

import com.example.LibraryManagementSystem.dto.Profile;
import com.example.LibraryManagementSystem.service.ProfileService;
import com.example.LibraryManagementSystem.structure.ResponseStructure;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/profiles")
public class ProfileController {

    @Autowired
    ProfileService profileService;

    @PostMapping
    public ResponseEntity<ResponseStructure<Profile>> createProfile(@Valid @RequestBody Profile profile) {
        return profileService.saveProfile(profile);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseStructure<Profile>> getProfileById(@PathVariable int id) {
        return profileService.getProfileById(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResponseStructure<Profile>> updateProfile(@PathVariable int id, @Valid @RequestBody Profile profile) {
        return profileService.updateProfile(id, profile);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseStructure<String>> deleteProfile(@PathVariable int id) {
        return profileService.deleteProfile(id);
    }
}
