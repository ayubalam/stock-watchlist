package com.stockwatchlist.Controller; // 1. CORRECT PACKAGE (Not nested under service)

import com.stockwatchlist.model.Watchlist; // Correct import for Watchlist model
import com.stockwatchlist.service.Stockservice;
import com.stockwatchlist.service.Userservice;
import com.stockwatchlist.service.WatchlistService; // 2. CORRECT PACKAGE/CLASS
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.io.IOException;
import java.time.LocalDateTime;

@Controller
@RequestMapping("/watchlist")
public class WatchlistController {

    // Autowired Service Dependencies
    @Autowired
    private WatchlistService watchlistService; // 3. CRITICAL FIX: Inject the Service, not the Controller
    @Autowired
    private Stockservice stockService;
    @Autowired
    private Userservice userService;

    // MOCK USER ID: Replace with logic to retrieve actual user ID from security context in a production app.
    private final Long MOCK_USER_ID = 1L;

    // 1. Display the Watchlist View
    @GetMapping
    public String viewWatchlist(Model model) {
        // This now calls the correct method on the correct service object.
        model.addAttribute("watchlistItems", watchlistService.findByUserId(MOCK_USER_ID));
        return "watchlist";
    }

    // 2. Display the Add Stock Form
    @GetMapping("/stocks/add")
    public String showAddStockForm(Model model) {
        model.addAttribute("watchlistItem", new Watchlist());
        model.addAttribute("availableStocks", stockService.findAllStocks());
        return "stocks/add-stock";
    }

    // 3. Handle Add Stock Submission (Target Price and Notes)
    @PostMapping("/add")
    public String addStockToWatchlist(@ModelAttribute Watchlist watchlistItem, @RequestParam("stockId") Long stockId) {

        watchlistItem.setStock(stockService.findStockById(stockId));
        watchlistItem.setUser(userService.findUserById(MOCK_USER_ID));
        watchlistItem.setAddedDate(LocalDateTime.now());

        // This now calls the correct method on the correct service object.
        watchlistService.save(watchlistItem);

        return "redirect:/watchlist";
    }

    // 4. Delete Watchlist Item
    @GetMapping("/delete/{id}")
    public String deleteWatchlistItem(@PathVariable("id") Long watchlistId) {
        // This now calls the correct method on the correct service object.
        watchlistService.deleteById(watchlistId);
        return "redirect:/watchlist";
    }

    // 5. Export Report (CSV)
    @GetMapping("/export/csv")
    public void exportToCsv(HttpServletResponse response) throws IOException {
        // This now calls the correct method on the correct service object.
        watchlistService.exportWatchlistToCsv(MOCK_USER_ID, response);
    }
}