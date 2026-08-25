package com.demo.legacy;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.RejectedExecutionException;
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

        // SRAO: Replaced explicit null and empty string check with Optional.ofNullable and orElse.
        customer = Optional.ofNullable(customer)
                         .filter(s -> !s.trim().isEmpty())
                         .orElse("UNKNOWN");

        // SRAO: Replaced explicit null and empty string check with Optional.ofNullable and orElse.
        status = Optional.ofNullable(status)
                       .filter(s -> !s.trim().isEmpty())
                       .orElse("NEW");

        // SRAO: Replaced raw List with a generic List<String> to eliminate unchecked cast warnings.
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

        // SRAO: Replaced traditional for-loop with Stream API and Collectors.joining for string concatenation.
        String itemBufferString = items.stream().collect(Collectors.joining(","));

        return "Customer: "
                + customer
                + " | Status: "
                + normalizedStatus
                + " | Items: "
                + itemBufferString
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
    public CompletableFuture<String> processOrderAsync(final String customer) {
        CompletableFuture<String> future = new CompletableFuture<>();

        // SRAO: Removed synchronized keyword as CompletableFuture handles asynchronous execution.
        Thread.ofVirtual().start(() -> {
            try {
                // SRAO: Replaced blocking Thread.sleep() with a non-blocking CompletableFuture delay.
                CompletableFuture.delayedExecutor(500, TimeUnit.MILLISECONDS).execute(() -> {
                    try {
                        String result =
                                "Order processed for customer: " + customer;

                        future.complete(result); // SRAO: Replaced callback.onComplete with future.complete.

                    } catch (RuntimeException e) { // SRAO: Replaced generic Exception with specific RuntimeException.
                        future.completeExceptionally(e); // SRAO: Replaced callback.onError with future.completeExceptionally.
                    }
                });

            } catch (RejectedExecutionException exception) { // SRAO: Replaced generic Exception with specific RejectedExecutionException.
                future.completeExceptionally(exception); // SRAO: Replaced callback.onError with future.completeExceptionally.
            }
        });
        return future;
    }
}
