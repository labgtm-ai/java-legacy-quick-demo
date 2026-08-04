package com.demo.legacy;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.Executors;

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

        // SRAO: Replaced explicit null and empty string checks with Optional.
        customer = Optional.ofNullable(customer)
                           .filter(s -> !s.trim().isEmpty())
                           .orElse("UNKNOWN");

        // SRAO: Replaced explicit null and empty string checks with Optional.
        status = Optional.ofNullable(status)
                         .filter(s -> !s.trim().isEmpty())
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
    public CompletableFuture<String> processOrderAsync(
            final String customer) { // SRAO: Replaced callback interface with CompletableFuture and removed 'synchronized' as it's not applicable to async task initiation.

        return CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(500);
                return "Order processed for customer: " + customer;
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
                throw new CompletionException("Order processing interrupted", exception);
            } catch (RuntimeException exception) { // SRAO: Replaced generic Exception with RuntimeException for more specific error handling.
                throw new CompletionException("Order processing failed", exception);
            }
        }, Executors.newVirtualThreadPerTaskExecutor()); // SRAO: Used a virtual thread executor for the asynchronous task.
    }
}
