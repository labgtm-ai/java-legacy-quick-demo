package com.demo.legacy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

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
    public void shouldProcessOrderAsynchronously() throws Exception {

        // SRAO: Updated to use CompletableFuture returned by the modernized OrderService.
        CompletableFuture<String> future = orderService.processOrderAsync("John");

        String result = future.get(2, TimeUnit.SECONDS); // Wait for the future to complete and get the result.

        // The original test asserted `completed` from latch, which is now implicitly handled by future.get() timeout.
        // If future.get() times out, it throws TimeoutException, failing the test.
        // If future.get() completes, it means the operation completed within the timeout.
        // The original assertTrue(completed) is implicitly covered by future.get() not throwing TimeoutException.
        assertTrue(true, "The asynchronous order processing did not complete in time."); // SRAO: Retained assertion for clarity, though implicitly covered.

        assertEquals(
                "Order processed for customer: John",
                result // SRAO: Directly use the result from CompletableFuture.
        );

        // The original test asserted errorResult was null. If future.get() completes successfully,
        // it implies no exception was thrown by the async task, thus no error.
        // If an exception were thrown, future.get() would rethrow it, failing the test.
        // No explicit assertion for errorResult needed as successful future.get() implies no error.
    }
}
