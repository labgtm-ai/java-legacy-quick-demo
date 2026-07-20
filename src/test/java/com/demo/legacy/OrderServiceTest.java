package com.demo.legacy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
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

        // SRAO: Removed CountDownLatch as CompletableFuture handles asynchronous completion and waiting.

        final AtomicReference<String> successResult =
                new AtomicReference<String>();

        final AtomicReference<Exception> errorResult =
                new AtomicReference<Exception>();

        // SRAO: Updated to use CompletableFuture returned by the modernized processOrderAsync method.
        CompletableFuture<String> future = orderService.processOrderAsync("John");

        try {
            // SRAO: Await the completion of the CompletableFuture with a timeout, similar to the original latch.await.
            String result = future.get(2, TimeUnit.SECONDS);
            successResult.set(result);
        } catch (Exception e) { // Catch all exceptions from future.get()
            errorResult.set(e);
        }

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