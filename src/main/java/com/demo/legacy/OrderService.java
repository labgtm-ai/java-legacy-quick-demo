package com.demo.legacy;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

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

    // SRAO: Use ScheduledExecutorService for non-blocking delays instead of Thread.sleep()
    private final ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();

    /**
     * Generates a simple order summary.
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

        // SRAO: Replaced explicit null check with Optional.ofNullable and filter for empty string
        customer = Optional.ofNullable(customer)
                           .filter(s -> !s.trim().isEmpty())
                           .orElse("UNKNOWN");

        status = Optional.ofNullable(status)
                         .filter(s -> !s.trim().isEmpty())
                         .orElse("NEW");

        // SRAO: Replaced raw List with generic List<String> to remove unchecked cast warning
        List<String> items = new ArrayList<>();

        items.add("BOOK");
        items.add("LAPTOP");

        // SRAO: Replaced traditional switch statement with a switch expression for conciseness.
        String normalizedStatus = switch (status.toUpperCase()) {
            case "NEW" -> "NEW";
            case "PROCESSING" -> "PROCESSING";
            case "COMPLETED" -> "COMPLETED";
            default -> "UNKNOWN";
        };

        // SRAO: Replaced traditional for-loop with Stream API and Collectors.joining
        String itemSummary = items.stream().collect(Collectors.joining(","));

        // SRAO: Replaced string concatenation with StringBuilder for efficient string construction.
        return new StringBuilder("Customer: ")
                .append(customer)
                .append(" | Status: ")
                .append(normalizedStatus)
                .append(" | Items: ")
                .append(itemSummary)
                .append(" | Processed: true")
                .toString();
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
    public synchronized CompletableFuture<String> processOrderAsync(
            final String customer) {

        // SRAO: Replaced callback interface with CompletableFuture for asynchronous result handling.
        CompletableFuture<String> future = new CompletableFuture<>();
        scheduler.schedule(() -> {
            try {
                String result =
                        "Order processed for customer: " + customer;
                future.complete(result);
            } catch (RuntimeException exception) { // SRAO: Replaced generic Exception with RuntimeException for more specific error handling.
                future.completeExceptionally(exception);
            }
        }, 500, TimeUnit.MILLISECONDS);
        return future;
    }
}
