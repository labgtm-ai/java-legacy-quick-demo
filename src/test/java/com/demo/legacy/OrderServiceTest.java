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

        // SRAO: The OrderCallback interface has been removed from OrderService and replaced by CompletableFuture.
        CompletableFuture<String> future = orderService.processOrderAsync("John");

        // Wait for the CompletableFuture to complete, with a timeout.
        // future.get() will throw TimeoutException if it doesn't complete in time,
        // or ExecutionException if the async task threw an exception.
        String result = future.get(2, TimeUnit.SECONDS);

        // The original assertion for completion within time is implicitly handled by future.get() timeout.
        // If it completes successfully, the test continues; otherwise, an exception is thrown.

        assertEquals(
                "Order processed for customer: John",
                result
        );

        // The original assertion for no error is implicitly handled by future.get().
        // If an error occurred, future.get() would have thrown an ExecutionException.
    }
}
