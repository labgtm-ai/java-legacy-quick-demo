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

    // SRAO: Removed OrderCallback interface, as its functionality is now handled by CompletableFuture.
    // /**
    //  * Legacy callback contract.
    //  */
    // public interface OrderCallback {
    //
    //     void onComplete(String result);
    //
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
    public String generateOrderSummary(
            String customer,
            String status) {

        // SRAO: Replaced explicit null and empty/blank string check with Optional.ofNullable and isBlank()
        customer = Optional.ofNullable(customer).filter(s -> !s.isBlank()).orElse("UNKNOWN");

        // SRAO: Replaced explicit null and empty/blank string check with Optional.ofNullable and isBlank()
        status = Optional.ofNullable(status).filter(s -> !s.isBlank()).orElse("NEW");

        List<String> items = new ArrayList<>(); // SRAO: Replaced raw List with generic List<String> to eliminate unchecked cast and rawtypes warnings.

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
        String itemSummary = items.stream().collect(Collectors.joining(","));

        // SRAO: Replaced string concatenation with StringBuilder for improved performance and readability.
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
    public synchronized CompletableFuture<String> processOrderAsync( // SRAO: Replaced the OrderCallback parameter and void return type with a CompletableFuture<String> return type.
            final String customer) {

        // The method now directly returns a CompletableFuture, eliminating the need for the callback parameter and its handling.
        return CompletableFuture.supplyAsync(() -> {
            // This block executes after the delay
            return "Order processed for customer: " + customer;
        }, CompletableFuture.delayedExecutor(500, TimeUnit.MILLISECONDS));
    }
}
