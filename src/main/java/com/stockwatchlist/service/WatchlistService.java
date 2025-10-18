package com.stockwatchlist.service;

import com.stockwatchlist.model.Watchlist;
import com.stockwatchlist.repository.WatchlistRepository;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@Service
public class WatchlistService {

    @Autowired
    private WatchlistRepository watchlistRepository;

    // Fixes 'Cannot resolve method findByUserId'
    public List<Watchlist> findByUserId(Long userId) {
        return watchlistRepository.findByUserUserId(userId);
    }

    // Fixes 'Cannot resolve method save'
    public void save(Watchlist watchlistItem) {
        watchlistRepository.save(watchlistItem);
    }

    // Fixes 'Cannot resolve method deleteById'
    public void deleteById(Long watchlistId) {
        watchlistRepository.deleteById(watchlistId);
    }

    // Fixes 'Cannot resolve method exportWatchlistToCsv'
    public void exportWatchlistToCsv(Long userId, HttpServletResponse response) throws IOException {
        response.setContentType("text/csv");
        response.setHeader("Content-Disposition", "attachment; filename=\"watchlist_report.csv\"");

        List<Watchlist> items = findByUserId(userId);

        try (PrintWriter writer = response.getWriter()) {
            writer.println("Symbol,Name,Current Price,Target Price,Notes,Added Date");

            for (Watchlist item : items) {
                String notesEscaped = item.getNotes() != null ? item.getNotes().replace("\"", "\"\"") : "";

                String csvRow = String.format("%s,%s,%s,%s,\"%s\",%s",
                        item.getStock().getSymbol(),
                        item.getStock().getName(),
                        item.getStock().getCurrentPrice(),
                        item.getTargetPrice(),
                        notesEscaped,
                        item.getAddedDate()
                );
                writer.println(csvRow);
            }
        }
    }
}