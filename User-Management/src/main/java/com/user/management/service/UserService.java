package com.user.management.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.user.management.exception.DuplicateEmailException;
import com.user.management.exception.ResourceNotFoundException;
import com.user.management.model.User;
import com.user.management.repository.UserRepository;

@Service
@Transactional
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User createUser(User user) {
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new DuplicateEmailException("Email is already registered");
        }
        user.setUserId(null);
        return userRepository.save(user);
    }

    @Transactional(readOnly = true)
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Transactional(readOnly = true)
    public User getUserById(Long userId) {
        return userRepository.findById(userId)
            .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + userId));
    }

    public User updateUser(Long userId, User updatedUser) {
        User existingUser = getUserById(userId);

        userRepository.findByEmail(updatedUser.getEmail())
            .filter(user -> !user.getUserId().equals(userId))
            .ifPresent(user -> {
                throw new DuplicateEmailException("Email is already used by another user");
            });

        existingUser.setName(updatedUser.getName());
        existingUser.setEmail(updatedUser.getEmail());
        existingUser.setRole(updatedUser.getRole());

        return userRepository.save(existingUser);
    }

    public void deleteUser(Long userId) {
        User user = getUserById(userId);
        userRepository.delete(user);
    }
}
