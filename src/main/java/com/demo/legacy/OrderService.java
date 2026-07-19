package com.demo.legacy;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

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

    // SRAO: Using a ScheduledExecutorService backed by virtual threads for non-blocking delays.
    private static final ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor(Thread.ofVirtual().factory());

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
            String customerParam,
            String statusParam) {

        // SRAO: Replaced explicit null and empty string checks with Optional.ofNullable and orElse.
        String customer = Optional.ofNullable(customerParam)
                .filter(s -> !s.trim().isEmpty())
                .orElse("UNKNOWN");

        String status = Optional.ofNullable(statusParam)
                .filter(s -> !s.trim().isEmpty())
                .orElse("NEW");

        // SRAO: Replaced raw List with a generic List<String> to eliminate unchecked cast warnings.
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

        // SRAO: Replaced traditional for-loop and StringBuffer with String.join for conciseness.
        String itemString = String.join(",", items);

        return "Customer: "
                + customer
                + " | Status: "
                + normalizedStatus
                + " | Items: "
                + itemString
                + " | Processed: true";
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
    // SRAO: Replaced the OrderCallback interface with CompletableFuture for asynchronous result handling.
    public synchronized CompletableFuture<String> processOrderAsync(
            final String customer) {

        CompletableFuture<String> future = new CompletableFuture<>();

        // SRAO: Replaced Thread.sleep() with a scheduled task using ScheduledExecutorService for non-blocking delay.
        // SRAO: Replaced anonymous inner class for Runnable with a lambda expression.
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
