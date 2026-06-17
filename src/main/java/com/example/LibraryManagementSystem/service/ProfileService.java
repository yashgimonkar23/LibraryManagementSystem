package com.example.LibraryManagementSystem.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.LibraryManagementSystem.dao.ProfileDao;
import com.example.LibraryManagementSystem.dto.Profile;
import com.example.LibraryManagementSystem.exception.ResourceNotFoundException;
import com.example.LibraryManagementSystem.structure.ResponseStructure;

@Service
public class ProfileService {

    @Autowired
    ProfileDao profileDao;

    public ResponseEntity<ResponseStructure<Profile>> saveProfile(Profile profile) {
        Profile saved = profileDao.saveProfile(profile);
        ResponseStructure<Profile> rs = new ResponseStructure<>();
        rs.setStatusCode(HttpStatus.CREATED.value());
        rs.setMessage("Profile created successfully");
        rs.setData(saved);
        return ResponseEntity.status(HttpStatus.CREATED).body(rs);
    }

    public ResponseEntity<ResponseStructure<Profile>> getProfileById(int id) {
        Profile profile = profileDao.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Profile not found with id: " + id));
        ResponseStructure<Profile> rs = new ResponseStructure<>();
        rs.setStatusCode(HttpStatus.OK.value());
        rs.setMessage("Profile fetched successfully");
        rs.setData(profile);
        return ResponseEntity.ok(rs);
    }

    public ResponseEntity<ResponseStructure<Profile>> updateProfile(int id, Profile updatedProfile) {
        Profile existing = profileDao.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Profile not found with id: " + id));
        existing.setMail(updatedProfile.getMail());
        existing.setPhone(updatedProfile.getPhone());
        existing.setAddress(updatedProfile.getAddress());
        Profile saved = profileDao.updateProfile(existing);
        ResponseStructure<Profile> rs = new ResponseStructure<>();
        rs.setStatusCode(HttpStatus.OK.value());
        rs.setMessage("Profile updated successfully");
        rs.setData(saved);
        return ResponseEntity.ok(rs);
    }

    public ResponseEntity<ResponseStructure<String>> deleteProfile(int id) {
        profileDao.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Profile not found with id: " + id));
        profileDao.deleteProfile(id);
        ResponseStructure<String> rs = new ResponseStructure<>();
        rs.setStatusCode(HttpStatus.OK.value());
        rs.setMessage("Profile deleted successfully");
        rs.setData("Profile with id " + id + " has been deleted");
        return ResponseEntity.ok(rs);
    }
}
