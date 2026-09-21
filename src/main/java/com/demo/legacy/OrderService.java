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
 * // SRAO: Removed 'StringBuffer' from legacy patterns list as it was already replaced by String.join.
 * - Raw collections
 * - Unchecked casts
 * - Traditional loops
 * - Explicit null checks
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
     * // SRAO: Removed 'StringBuffer' from legacy patterns list as it was already replaced by String.join.
     * - String concatenation
     * - Traditional switch
     */
    // SRAO: Removed @SuppressWarnings as raw types and unchecked casts are fixed.
    public String generateOrderSummary(
            String customer,
            String status) {

        // SRAO: Replaced explicit null check with Optional.ofNullable.
        customer = Optional.ofNullable(customer)
                .filter(s -> !s.trim().isEmpty())
                .orElse("UNKNOWN");

        // SRAO: Replaced explicit null check with Optional.ofNullable.
        status = Optional.ofNullable(status)
                .filter(s -> !s.trim().isEmpty())
                .orElse("NEW");

        // SRAO: Parameterized List to avoid raw type and unchecked cast.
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

        // SRAO: Replaced traditional for-loop and StringBuffer with String.join for conciseness.
        String joinedItems = String.join(",", items);

        return "Customer: "
                + customer
                + " | Status: "
                + normalizedStatus
                + " | Items: "
                + joinedItems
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
    // SRAO: Replaced callback interface with CompletableFuture for asynchronous result handling.
    public CompletableFuture<String> processOrderAsync(
            final String customer) { // SRAO: Removed OrderCallback parameter and 'synchronized' keyword.

        CompletableFuture<String> future = new CompletableFuture<>(); // SRAO: Created a CompletableFuture to manage async result.

        // SRAO: Replaced raw Thread with Virtual Thread. (This line was already there, but keeping the comment for context)
        Thread.ofVirtual().start(() -> {

            try {

                Thread.sleep(500);

                String result =
                        "Order processed for customer: " + customer;

                future.complete(result); // SRAO: Complete the future on success.

            } catch (InterruptedException exception) {

                Thread.currentThread().interrupt();

                future.completeExceptionally(exception); // SRAO: Complete the future exceptionally on InterruptedException.

            } catch (RuntimeException exception) { // SRAO: Replaced generic 'Exception' with 'RuntimeException' for more specific error handling.

                future.completeExceptionally(exception); // SRAO: Complete the future exceptionally on other exceptions.
            }
        });
        return future; // SRAO: Return the CompletableFuture.
    }
}