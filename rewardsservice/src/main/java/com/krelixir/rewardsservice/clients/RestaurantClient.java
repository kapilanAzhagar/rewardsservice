package com.krelixir.rewardsservice.clients;


import com.krelixir.rewardsservice.model.ReservationTransaction;
import io.github.resilience4j.bulkhead.annotation.Bulkhead;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class RestaurantClient {

    @Cacheable(value = "restaurants", key = "#customerId + ':' + #from + ':' + #to")
    @Retry(name = "upstreamRetry")
    @CircuitBreaker(name = "upstreamCB", fallbackMethod = "fallbackReservations")
    @Bulkhead(name = "upstreamBulkhead")
    public List<ReservationTransaction> fetchReservations(String customerId, LocalDate from, LocalDate to) {
        return List.of(
                new ReservationTransaction("R1", customerId, LocalDate.now().minusDays(9)),
                new ReservationTransaction("R2", customerId, LocalDate.now().minusDays(8)),
                new ReservationTransaction("R3", customerId, LocalDate.now().minusDays(3))
        );
    }

    public List<ReservationTransaction> fallbackReservations(String customerId, LocalDate from, LocalDate to, Throwable t) {
        return List.of();
    }
}

