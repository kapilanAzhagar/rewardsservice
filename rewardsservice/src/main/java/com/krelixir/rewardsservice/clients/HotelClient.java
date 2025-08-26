package com.krelixir.rewardsservice.clients;


import com.krelixir.rewardsservice.model.StayTransaction;
import io.github.resilience4j.bulkhead.annotation.Bulkhead;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class HotelClient {

    @Cacheable(value = "hotels", key = "#customerId + ':' + #from + ':' + #to")
    @Retry(name = "upstreamRetry")
    @CircuitBreaker(name = "upstreamCB", fallbackMethod = "fallbackStays")
    @Bulkhead(name = "upstreamBulkhead")
    public List<StayTransaction> fetchStays(String customerId, LocalDate from, LocalDate to) {
        // MOCK data - in real life use WebClient and map responses
        return List.of(
                new StayTransaction("S1", customerId, LocalDate.now().minusDays(10), 3),
                new StayTransaction("S2", customerId, LocalDate.now().minusDays(40), 2)
        );
    }

    public List<StayTransaction> fallbackStays(String customerId, LocalDate from, LocalDate to, Throwable t) {
        // fallback: empty list (or cached snapshot)
        return List.of();
    }
}

