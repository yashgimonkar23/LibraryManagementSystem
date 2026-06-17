package com.example.LibraryManagementSystem.dao;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.LibraryManagementSystem.dto.Profile;
import com.example.LibraryManagementSystem.repository.ProfileRepository;

@Component
public class ProfileDao {

    @Autowired
    ProfileRepository profileRepo;

    public Profile saveProfile(Profile profile) {
        return profileRepo.save(profile);
    }

    public Optional<Profile> findById(int id) {
        return profileRepo.findById(id);
    }

    public Profile updateProfile(Profile profile) {
        return profileRepo.save(profile);
    }

    public void deleteProfile(int id) {
        profileRepo.deleteById(id);
    }
}
