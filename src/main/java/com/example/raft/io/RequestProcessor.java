package com.example.raft.io;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class RequestProcessor {
    private static final ExecutorService executorService = Executors.newFixedThreadPool(10);
    private final AtomicInteger pendingRequests = new AtomicInteger(0);
    private final RequestHandler requestHandler;
    private final ResponseHandler responseHandler;
    private final int processingDelayMs;

    public RequestProcessor(RequestHandler requestHandler, ResponseHandler responseHandler, int processingDelayMs) {
        this.requestHandler = requestHandler;
        this.responseHandler = responseHandler;
        this.processingDelayMs = processingDelayMs;
    }

    public void processRequest(Request request) {
        executorService.submit(() -> {
            pendingRequests.incrementAndGet();
            requestHandler.handleRequest(request);
            try {
                Thread.sleep(processingDelayMs);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            responseHandler.handleResponse(new Response(request, "Processed"));
            pendingRequests.decrementAndGet();
        });
    }

    public int getPendingRequests() {
        return pendingRequests.get();
    }

    public void shutdown() {
        executorService.shutdown();
        try {
            if (!executorService.awaitTermination(1, TimeUnit.SECONDS)) {
                executorService.shutdownNow();
            }
        } catch (InterruptedException e) {
            executorService.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}