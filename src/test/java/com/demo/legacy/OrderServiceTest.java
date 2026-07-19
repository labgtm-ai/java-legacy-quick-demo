package com.demo.legacy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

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

        final AtomicReference<String> successResult = new AtomicReference<>();
        final AtomicReference<Exception> errorResult = new AtomicReference<>();

        // SRAO: The modernized OrderService.processOrderAsync now returns a CompletableFuture.
        CompletableFuture<String> future = orderService.processOrderAsync("John");

        try {
            // SRAO: Use CompletableFuture.get() with a timeout to await the result, replacing CountDownLatch.
            String result = future.get(2, TimeUnit.SECONDS);
            successResult.set(result);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            errorResult.set(e);
        }

        // SRAO: The original assertion for completion within time is implicitly handled by future.get() not throwing TimeoutException.
        // If a TimeoutException occurs, the test will fail, fulfilling the original intent.
        // We can add an explicit check if errorResult contains a TimeoutException to be more specific.
        assertTrue(errorResult.get() == null || !(errorResult.get() instanceof TimeoutException),
                "The asynchronous order processing did not complete in time.");

        assertEquals(
                "Order processed for customer: John",
                successResult.get()
        );

        assertEquals(
                null,
                errorResult.get()
        );
    }
}