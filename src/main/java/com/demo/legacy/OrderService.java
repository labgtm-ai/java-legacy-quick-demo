package com.demo.legacy;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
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

        // SRAO: Replaced explicit null check with Optional.ofNullable and orElse.
        customer = Optional.ofNullable(customer)
                .filter(s -> !s.trim().isEmpty())
                .orElse("UNKNOWN");

        status = Optional.ofNullable(status)
                .filter(s -> !s.trim().isEmpty())
                .orElse("NEW");

        // SRAO: Replaced raw List with generic List<String> to eliminate unchecked cast.
        List<String> items = new ArrayList<>();

        items.add("BOOK");
        items.add("LAPTOP");

        String normalizedStatus;

        switch (status.toUpperCase()) {

            case "NEW":
                normalizedStatus = "NEW";
                break;

            case "PROCESSING":
                normalizedStatus = "PROCESSING";
                break;

            case "COMPLETED":
                normalizedStatus = "COMPLETED";
                break;

            default:
                normalizedStatus = "UNKNOWN";
                break;
        }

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
    // SRAO: Replaced callback interface with CompletableFuture return type for asynchronous results.
    public synchronized CompletableFuture<String> processOrderAsync(final String customer) {
        return CompletableFuture.supplyAsync(() -> {
            // Simulate work that might take time, but the delay itself is non-blocking
            return "Order processed for customer: " + customer;
        }, CompletableFuture.delayedExecutor(500, TimeUnit.MILLISECONDS));
    }
}
