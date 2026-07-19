package com.demo.legacy;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

import org.springframework.stereotype.Service;

/**
 * Legacy order service used for the SRAO modernization demo.
 *
 * Intentionally included patterns:
 * - Raw collections
 * - Unchecked casts
 * - Traditional loops
 * - Explicit null checks
 * - StringBuffer
 * - String concatenation
 * - Traditional switch statement
 * - Thread
 * - Runnable
 * - Anonymous inner class
 * - synchronized method
 * - Thread.sleep()
 * - Callback interface
 */
@Service
public class OrderService {

    // SRAO: Removed OrderCallback interface as it's replaced by CompletableFuture return type.

    /**
     * Generates a simple order summary.
     *
     * Legacy patterns:
     * - Raw List
     * - Unchecked cast
     * - Indexed loop
     * - Explicit null checks
     * - StringBuffer
     * - String concatenation
     * - Traditional switch
     */
    public String generateOrderSummary(
            String customer,
            String status) {

        // SRAO: Replaced explicit null and empty string check with Optional for cleaner handling.
        customer = Optional.ofNullable(customer)
                           .filter(s -> !s.trim().isEmpty())
                           .orElse("UNKNOWN");

        // SRAO: Replaced explicit null and empty string check with Optional for cleaner handling.
        status = Optional.ofNullable(status)
                         .filter(s -> !s.trim().isEmpty())
                         .orElse("NEW");

        List<String> items = new ArrayList<>(); // SRAO: Parameterized List to remove unchecked cast.

        items.add("BOOK");
        items.add("LAPTOP");

        // SRAO: Replaced traditional switch statement with a switch expression for conciseness.
        String normalizedStatus = switch (status.toUpperCase()) {
            case "NEW" -> "NEW";
            case "PROCESSING" -> "PROCESSING";
            case "COMPLETED" -> "COMPLETED";
            default -> "UNKNOWN";
        };

        // SRAO: Replaced traditional for-loop with String.join for concise string concatenation.
        String itemSummary = String.join(",", items);

        // SRAO: Replaced string concatenation with StringBuilder for explicit string building.
        StringBuilder summaryBuilder = new StringBuilder();
        summaryBuilder.append("Customer: ").append(customer)
                      .append(" | Status: ").append(normalizedStatus)
                      .append(" | Items: ").append(itemSummary)
                      .append(" | Processed: true");
        return summaryBuilder.toString();
    }

    /**
     * Simulates asynchronous legacy order processing.
     *
     * Legacy patterns:
     * - synchronized method
     * - Thread
     * - Runnable
     * - Anonymous inner class
     * - Blocking Thread.sleep()
     * - Callback interface
     */
    public CompletableFuture<String> processOrderAsync( // SRAO: Changed return type to CompletableFuture<String> and removed OrderCallback parameter.
            final String customer) {

        return CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(500); // SRAO: Blocking sleep is now within an async task, not blocking the calling thread.
                return "Order processed for customer: " + customer;
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                // SRAO: Replaced generic RuntimeException wrapper with a more descriptive message.
                throw new RuntimeException("Order processing interrupted", e); // Propagate as unchecked to be caught by exceptionally
            }
        });
    }
}
