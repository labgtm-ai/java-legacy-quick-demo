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
    public String generateOrderSummary(
            String customer,
            String status) {

        // SRAO: Replaced explicit null and empty string checks with Optional.ofNullable and orElse.
        customer = Optional.ofNullable(customer)
                .filter(s -> !s.trim().isEmpty())
                .orElse("UNKNOWN");

        status = Optional.ofNullable(status)
                .filter(s -> !s.trim().isEmpty())
                .orElse("NEW");

        // SRAO: Replaced raw List with generic List<String> to avoid unchecked cast warnings.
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

        // SRAO: Replaced traditional for-loop with String.join for concise string concatenation.
        String itemSummary = String.join(",", items);

        // SRAO: Replaced string concatenation with StringBuilder for clarity and potential performance in complex scenarios.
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
    public synchronized CompletableFuture<String> processOrderAsync( // SRAO: Replaced callback interface with CompletableFuture return type.
            final String customer) {

        // SRAO: Removed callback null check as it's no longer needed.

        // SRAO: Replaced blocking Thread.sleep with non-blocking CompletableFuture.delayedExecutor for asynchronous delay.
        return CompletableFuture.supplyAsync(() -> {
            String result =
                    "Order processed for customer: " + customer;
            return result;
        }, CompletableFuture.delayedExecutor(500, TimeUnit.MILLISECONDS));
    }
}
