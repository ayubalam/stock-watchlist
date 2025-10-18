package com.stockwatchlist.repository;

import com.stockwatchlist.model.Watchlist;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface WatchlistRepository extends JpaRepository<Watchlist, Long> {
    // Custom query method: Finds all watchlist entries associated with a specific user_id
    List<Watchlist> findByUserUserId(Long userId);
}