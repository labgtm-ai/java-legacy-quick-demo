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

    // SRAO: Removed OrderCallback interface as it's replaced by CompletableFuture.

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
    public String generateOrderSummary( // SRAO: Removed @SuppressWarnings for rawtypes and unchecked casts.
            String customer,
            String status) {

        // SRAO: Replaced explicit null check with Optional.ofNullable and orElse.
        customer = Optional.ofNullable(customer)
                           .filter(s -> !s.trim().isEmpty())
                           .orElse("UNKNOWN");

        // SRAO: Replaced explicit null check with Optional.ofNullable and orElse.
        status = Optional.ofNullable(status)
                         .filter(s -> !s.trim().isEmpty())
                         .orElse("NEW");

        List<String> items = new ArrayList<>(); // SRAO: Used generics to specify List<String> and diamond operator.

        items.add("BOOK");
        items.add("LAPTOP");

        String normalizedStatus = switch (status.toUpperCase()) { // SRAO: Replaced traditional switch statement with a switch expression.
            case "NEW" -> "NEW";
            case "PROCESSING" -> "PROCESSING";
            case "COMPLETED" -> "COMPLETED";
            default -> "UNKNOWN";
        };

        String itemString = String.join(",", items); // SRAO: Replaced StringBuffer and for-loop with String.join for conciseness.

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
    public synchronized CompletableFuture<String> processOrderAsync( // SRAO: Changed method to return CompletableFuture<String> instead of using a callback interface.
            final String customer) {

        // SRAO: The callback interface logic is replaced by returning the CompletableFuture directly, allowing callers to chain operations.
        // Replaced blocking Thread.sleep with CompletableFuture for non-blocking asynchronous execution.
        return CompletableFuture.supplyAsync(() -> {
            // This task will be executed after the specified delay.
            // The delay itself is handled by CompletableFuture.delayedExecutor,
            // which uses a ScheduledThreadPoolExecutor internally, thus not blocking
            // the calling thread or a general-purpose ForkJoinPool thread during the delay.
            return "Order processed for customer: " + customer;
        }, CompletableFuture.delayedExecutor(500, TimeUnit.MILLISECONDS));
    }
}