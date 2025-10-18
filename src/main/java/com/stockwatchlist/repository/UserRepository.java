package com.stockwatchlist.repository;

import com.stockwatchlist.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    // Custom query method to find a user by their email for login/registration checks
    Optional<User> findByEmail(String email);
}