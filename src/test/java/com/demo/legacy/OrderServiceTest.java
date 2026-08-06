package com.demo.legacy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.concurrent.CompletableFuture; // SRAO: Added for modernized async API
import java.util.concurrent.ExecutionException; // SRAO: Added for handling CompletableFuture exceptions
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException; // SRAO: Added for handling CompletableFuture timeouts

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class OrderServiceTest {

    private OrderService orderService;

    @BeforeEach
    public void setUp() {
        orderService = new OrderService();
    }

    @Test
    public void shouldGenerateOrderSummary() {

        String result = orderService.generateOrderSummary(
                "John",
                "NEW"
        );

        assertEquals(
                "Customer: John | Status: NEW | Items: BOOK,LAPTOP | Processed: true",
                result
        );
    }

    @Test
    public void shouldUseDefaultValuesWhenInputsAreNull() {

        String result = orderService.generateOrderSummary(
                null,
                null
        );

        assertEquals(
                "Customer: UNKNOWN | Status: NEW | Items: BOOK,LAPTOP | Processed: true",
                result
        );
    }

    @Test
    public void shouldReturnUnknownForUnsupportedStatus() {

        String result = orderService.generateOrderSummary(
                "Mary",
                "INVALID"
        );

        assertEquals(
                "Customer: Mary | Status: UNKNOWN | Items: BOOK,LAPTOP | Processed: true",
                result
        );
    }

    @Test
    public void shouldProcessOrderAsynchronously() throws InterruptedException, ExecutionException, TimeoutException { // SRAO: Updated exceptions for CompletableFuture

        // SRAO: Replaced callback-based async processing with CompletableFuture.
        CompletableFuture<String> future = orderService.processOrderAsync("John");

        // The original test waited for 2 seconds. We'll use the same timeout for CompletableFuture.get().
        String result = future.get(2, TimeUnit.SECONDS);

        // The original test asserted that it completed in time.
        // If future.get() returns without throwing TimeoutException, it means it completed in time.
        // No explicit assertTrue(completed) is needed as TimeoutException would fail the test otherwise.

        assertEquals(
                "Order processed for customer: John",
                result // SRAO: Asserting directly on the CompletableFuture result.
        );

        // The original test asserted that no error occurred.
        // If future.get() throws an ExecutionException, it means an error occurred, failing the test.
        // So, no explicit check for errorResult.get() == null is needed.
    }
}