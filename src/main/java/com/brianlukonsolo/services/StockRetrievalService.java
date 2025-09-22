package com.brianlukonsolo.services;

import java.util.function.Function;

/**
 * A simple demo service that implements Java's {@link Function} interface.
 * It accepts a {@code Request} (with a stock symbol) and returns a {@code Response} (with a price).
 * In this demo, it always returns a fixed price.
 */
public class StockRetrievalService implements Function<StockRetrievalService.Request, StockRetrievalService.Response> {

    /**
     * Immutable request payload holding the stock symbol.
     * Using a Java record generates constructor, accessors, equals/hashCode, and toString for us.
     */
    public record Request(String symbol) { /* symbol e.g., "AAPL" */ }

    /**
     * Immutable response payload holding the stock price.
     * Another record for concise, value-based data transport.
     */
    public record Response(Double price) { /* price in the chosen currency */ }

    /**
     * Applies the function to the given request.
     * @param request the incoming request containing the stock symbol
     * @return a response with a (demo) price
     */
    @Override
    public Response apply(Request request) {
        // Normally you'd look up the symbol (request.symbol()) via an API or database.
        // For demo purposes, return a fixed price so the function is deterministic.
        return new Response(12345.0);
    }
}
