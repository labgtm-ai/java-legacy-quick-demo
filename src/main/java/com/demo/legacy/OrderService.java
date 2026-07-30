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

    // SRAO: Removed OrderCallback interface as it's replaced by CompletableFuture for asynchronous result handling.
    // public interface OrderCallback {
    //     void onComplete(String result);
    //     void onError(Exception exception);
    // }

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
    // SRAO: Replaced raw List with generic List<String> to avoid unchecked cast and removed @SuppressWarnings.
    public String generateOrderSummary(
            String customer,
            String status) {

        // SRAO: Replaced explicit null and empty string check with Optional.ofNullable, filter, and orElse.
        customer = Optional.ofNullable(customer)
                .filter(s -> !s.trim().isEmpty())
                .orElse("UNKNOWN");

        // SRAO: Replaced explicit null and empty string check with Optional.ofNullable, filter, and orElse.
        status = Optional.ofNullable(status)
                .filter(s -> !s.trim().isEmpty())
                .orElse("NEW");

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

        // SRAO: Replaced traditional for-loop with String.join for concatenating items.
        String itemSummary = String.join(",", items);

        // SRAO: Replaced implicit string concatenation with explicit StringBuilder for clarity and performance in complex scenarios.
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
    // SRAO: Replaced OrderCallback with CompletableFuture<String> for asynchronous result handling and removed synchronized.
    public CompletableFuture<String> processOrderAsync(final String customer) {
        return CompletableFuture.supplyAsync(() -> {
            // Simulate a non-blocking delay before producing the result.
            // The actual work happens after the delay.
            String result = "Order processed for customer: " + customer;
            return result;
        }, CompletableFuture.delayedExecutor(500, TimeUnit.MILLISECONDS))
        .exceptionally(throwable -> {
            // SRAO: Re-throw specific RuntimeExceptions or Errors directly to preserve their type and avoid unnecessary wrapping.
            if (throwable instanceof RuntimeException) {
                throw (RuntimeException) throwable;
            } else if (throwable instanceof Error) {
                throw (Error) throwable;
            } else {
                // This branch handles other Throwables (e.g., checked exceptions wrapped in CompletionException from other stages)
                // by wrapping them in a new RuntimeException for context.
                throw new RuntimeException("Error processing order for customer: " + customer, throwable);
            }
        });
    }
}
