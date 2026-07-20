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

    /**
     * Legacy callback contract.
     */
    // SRAO: Removed OrderCallback interface as its functionality is replaced by CompletableFuture.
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

        // SRAO: Replaced explicit null and empty string check with Optional for cleaner default value assignment.
        customer = Optional.ofNullable(customer).filter(s -> !s.trim().isEmpty()).orElse("UNKNOWN");

        // SRAO: Replaced explicit null and empty string check with Optional for cleaner default value assignment.
        status = Optional.ofNullable(status).filter(s -> !s.trim().isEmpty()).orElse("NEW");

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

        // SRAO: Replaced string concatenation with StringBuilder for explicit string construction.
        return new StringBuilder()
                .append("Customer: ")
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
    // SRAO: Method signature updated to return CompletableFuture<String> and remove the callback parameter, replacing the callback interface pattern.
    public synchronized CompletableFuture<String> processOrderAsync(
            String customer) {

        // SRAO: Replaced callback invocation with CompletableFuture.supplyAsync to return the result directly, handling exceptions via CompletableFuture's exceptional completion.
        return CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(500);
                return "Order processed for customer: " + customer;
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
                throw new RuntimeException("Order processing interrupted", exception);
            } // SRAO: Removed generic catch (Exception) as other exceptions are unchecked and will propagate naturally.
        });
    }
}
