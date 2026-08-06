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

        // SRAO: Replaced explicit null and empty string checks with Optional and String::isBlank.
        customer = Optional.ofNullable(customer)
                           .filter(s -> !s.isBlank())
                           .orElse("UNKNOWN");

        // SRAO: Replaced explicit null and empty string checks with Optional and String::isBlank.
        status = Optional.ofNullable(status)
                         .filter(s -> !s.isBlank())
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

        // SRAO: Replaced traditional for-loop with String.join for concise string concatenation.
        String itemSummary = String.join(",", items);

        // SRAO: Replaced direct string concatenation with StringBuilder for efficiency in a non-thread-safe context.
        StringBuilder summaryBuilder = new StringBuilder();
        summaryBuilder.append("Customer: ").append(customer);
        summaryBuilder.append(" | Status: ").append(normalizedStatus);
        summaryBuilder.append(" | Items: ").append(itemSummary);
        summaryBuilder.append(" | Processed: true");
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
    // SRAO: Replaced callback interface with CompletableFuture for asynchronous processing.
    public CompletableFuture<String> processOrderAsync(final String customer) {
        CompletableFuture<String> future = new CompletableFuture<>(); // SRAO: Initialized CompletableFuture to manage async result.

        // SRAO: Removed synchronized keyword as CompletableFuture handles concurrency.
        // SRAO: Replaced anonymous inner class for Runnable with a lambda expression.
        Thread.ofVirtual().start(() -> {
            try {
                Thread.sleep(500);
                String result = "Order processed for customer: " + customer;
                future.complete(result); // SRAO: Completed the future with the result.
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
                future.completeExceptionally(exception); // SRAO: Completed the future exceptionally on interruption.
            } catch (RuntimeException exception) { // SRAO: Replaced generic Exception with RuntimeException for more specificity.
                future.completeExceptionally(exception); // SRAO: Completed the future exceptionally on other errors.
            }
        });
        return future;
    }
}
