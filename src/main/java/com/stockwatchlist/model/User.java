package com.stockwatchlist.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId; // user_id

    @Column(length = 50, nullable = false)
    private String name; // name

    @Column(length = 100, nullable = false, unique = true)
    private String email; // email (unique)

    @Column(length = 20)
    private String contactNo; // contact_no

    @Column(length = 255, nullable = false)
    private String password; // Added for security/login

    @Column
    private LocalDateTime joinDate; // join_date

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Watchlist> watchlists; // One-to-Many relationship with Watchlist
}