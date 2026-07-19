package com.demo.legacy;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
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
    public String generateOrderSummary(
            String customer,
            String status) {

        // SRAO: Replaced explicit null and empty string checks with Optional for cleaner assignment.
        customer = Optional.ofNullable(customer)
                           .filter(s -> !s.trim().isEmpty())
                           .orElse("UNKNOWN");

        // SRAO: Replaced explicit null and empty string checks with Optional for cleaner assignment.
        status = Optional.ofNullable(status)
                         .filter(s -> !s.trim().isEmpty())
                         .orElse("NEW");

        // SRAO: Replaced raw List with generic List<String> to eliminate unchecked cast warnings.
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

        // SRAO: Replaced traditional for-loop with Stream API and Collectors.joining for concise string concatenation.
        String itemString = items.stream().collect(Collectors.joining(","));

        // SRAO: Replaced String concatenation with StringBuilder for improved performance and readability.
        return new StringBuilder("Customer: ")
                .append(customer)
                .append(" | Status: ")
                .append(normalizedStatus)
                .append(" | Items: ")
                .append(itemString)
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
    // SRAO: Replaced callback interface with CompletableFuture for asynchronous result handling.
    // SRAO: The synchronized keyword is removed as CompletableFuture handles concurrency and synchronization internally.
    public CompletableFuture<String> processOrderAsync(
            final String customer) {

        // SRAO: Replaced Thread.sleep() with CompletableFuture.delayedExecutor for a non-blocking, modern asynchronous delay.
        // SRAO: Anonymous inner class for Runnable was already replaced with a lambda expression.
        return CompletableFuture.supplyAsync(() -> {
            // The actual processing logic goes here.
            // The delay for the task's start is handled by the delayedExecutor.
            return "Order processed for customer: " + customer;
        }, CompletableFuture.delayedExecutor(500, TimeUnit.MILLISECONDS));
    }
}
