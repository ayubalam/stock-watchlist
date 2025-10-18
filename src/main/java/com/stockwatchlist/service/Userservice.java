package com.stockwatchlist.service;

import com.stockwatchlist.model.User;
import com.stockwatchlist.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
public class Userservice {

    @Autowired
    private UserRepository userRepository;

    public void registerUser(User user) {
        // Sets the join date before saving the user
        user.setJoinDate(LocalDateTime.now());
        // NOTE: In a production app, the password MUST be hashed (e.g., using BCrypt).
        userRepository.save(user);
    }

    // Used by WatchlistController to associate the watchlist item with a specific user (MOCK_USER_ID)
    public User findUserById(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found with ID: " + userId));
    }
}