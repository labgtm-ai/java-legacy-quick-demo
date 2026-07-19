package com.demo.legacy;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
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
    // SRAO: Replaced raw List type with generics to eliminate unchecked casts.
    public String generateOrderSummary(
            String customer,
            String status) {

        // SRAO: Replaced explicit null and empty string check with Optional.ofNullable and isBlank().
        customer = Optional.ofNullable(customer).filter(s -> !s.isBlank()).orElse("UNKNOWN");

        // SRAO: Replaced explicit null and empty string check with Optional.ofNullable and isBlank().
        status = Optional.ofNullable(status).filter(s -> !s.isBlank()).orElse("NEW");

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

        // SRAO: Replaced traditional for-loop and StringBuffer with Stream API and Collectors.joining for string concatenation.
        String itemSummary = items.stream().collect(Collectors.joining(","));

        return "Customer: "
                + customer
                + " | Status: "
                + normalizedStatus
                + " | Items: "
                + itemSummary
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
    public synchronized CompletableFuture<String> processOrderAsync(
            final String customer) {

        // SRAO: Replaced callback interface with CompletableFuture for asynchronous result handling.
        return CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(500);
                return "Order processed for customer: " + customer;
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
                throw new RuntimeException("Order processing interrupted", exception);
            } catch (RuntimeException exception) { // SRAO: Replaced generic Exception with RuntimeException for more specific error handling.
                throw new RuntimeException("Order processing failed", exception);
            }
        });
    }
}
