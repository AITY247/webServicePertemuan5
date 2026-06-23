package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.exception.ResourceNotFoundException;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    // GET ALL
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // GET BY ID
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    // CREATE
    public User createUser(User user) {
        return userRepository.save(user);
    }

    // UPDATE
    public User updateUser(Long id, User userDetails) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                new ResourceNotFoundException("User tidak ditemukan dengan id : " + id));

        user.setName(userDetails.getName());
        user.setEmail(userDetails.getEmail());
        user.setPhone(userDetails.getPhone());

        return userRepository.save(user);
    }

    // DELETE
    public void deleteUser(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                new ResourceNotFoundException("User tidak ditemukan dengan id : " + id));

        userRepository.delete(user);
    }

    // SEARCH BY NAME
    public List<User> getUsersByName(String name) {
        return userRepository.findByName(name);
    }

    // SEARCH BY EMAIL
    public List<User> searchUsersByEmailKeyword(String keyword) {
        return userRepository.findByEmailContaining(keyword);
    }
}