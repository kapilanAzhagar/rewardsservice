package com.krelixir.rewardsservice.clients;

import com.krelixir.rewardsservice.model.CasinoTransaction;
import io.github.resilience4j.bulkhead.annotation.Bulkhead;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class CasinoClient {

    @Cacheable(value = "casinos", key = "#customerId + ':' + #from + ':' + #to")
    @Retry(name = "upstreamRetry")
    @CircuitBreaker(name = "upstreamCB", fallbackMethod = "fallbackCasino")
    @Bulkhead(name = "upstreamBulkhead")
    public List<CasinoTransaction> fetchCasinoTxns(String customerId, LocalDate from, LocalDate to) {
        return List.of(
                new CasinoTransaction("C1", customerId, LocalDate.now().minusDays(2), 120.0),
                new CasinoTransaction("C2", customerId, LocalDate.now().minusDays(20), 55.5)
        );
    }

    public List<CasinoTransaction> fallbackCasino(String customerId, LocalDate from, LocalDate to, Throwable t) {
        return List.of();
    }
}
