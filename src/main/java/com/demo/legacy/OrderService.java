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
    // SRAO: Removed @SuppressWarnings as raw types and unchecked casts are addressed.
    public String generateOrderSummary(
            String customer,
            String status) {

        // SRAO: Replaced explicit null and empty string checks with Optional.ofNullable and orElse.
        customer = Optional.ofNullable(customer).filter(s -> !s.trim().isEmpty()).orElse("UNKNOWN");

        status = Optional.ofNullable(status).filter(s -> !s.trim().isEmpty()).orElse("NEW");

        // SRAO: Replaced raw List with generic List<String> to avoid unchecked cast.
        List<String> items = new ArrayList<>();

        items.add("BOOK");
        items.add("LAPTOP");

        // SRAO: Replaced traditional switch statement with a switch expression.
        String normalizedStatus = switch (status.toUpperCase()) {
            case "NEW" -> "NEW";
            case "PROCESSING" -> "PROCESSING";
            case "COMPLETED" -> "COMPLETED";
            default -> "UNKNOWN";
        };

        // SRAO: Replaced traditional for-loop with String.join for conciseness.
        String itemSummary = String.join(",", items);

        // SRAO: Replaced implicit StringBuffer usage (via string concatenation) with explicit StringBuilder.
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
    // SRAO: Replaced callback interface with CompletableFuture for asynchronous result handling.
    // SRAO: Removed synchronized as CompletableFuture handles concurrency.
    public CompletableFuture<String> processOrderAsync(final String customer) {

        // SRAO: Replaced blocking Thread.sleep with non-blocking CompletableFuture.delayedExecutor
        return CompletableFuture.supplyAsync(() -> {
            // The original logic was to call callback.onComplete(result) or callback.onError(exception).
            // With CompletableFuture, the result is returned directly, and exceptions cause the Future to complete exceptionally.
            return "Order processed for customer: " + customer;
        }, CompletableFuture.delayedExecutor(500, TimeUnit.MILLISECONDS));
        // The .exceptionally block is now handled by the consumer of this CompletableFuture.
    }
}
