package com.krelixir.rewardsservice.service;

import com.krelixir.rewardsservice.clients.CasinoClient;
import com.krelixir.rewardsservice.clients.HotelClient;
import com.krelixir.rewardsservice.clients.RestaurantClient;
import com.krelixir.rewardsservice.calculator.RewardsCalculator;
import com.krelixir.rewardsservice.dto.RewardsResponse;
import com.krelixir.rewardsservice.dto.Breakdown;
import com.krelixir.rewardsservice.model.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@Service
public class RewardsService {
    private static final Logger log = LoggerFactory.getLogger(RewardsService.class);

    private final HotelClient hotelClient;
    private final RestaurantClient restaurantClient;
    private final CasinoClient casinoClient;
    private final RewardsCalculator calculator;

    public RewardsService(HotelClient hotelClient,
                          RestaurantClient restaurantClient,
                          CasinoClient casinoClient,
                          RewardsCalculator calculator) {
        this.hotelClient = hotelClient;
        this.restaurantClient = restaurantClient;
        this.casinoClient = casinoClient;
        this.calculator = calculator;
    }

    public RewardsResponse calculateRewards(String customerId, LocalDate from, LocalDate to, boolean breakdown) {
        // call upstreams concurrently
        CompletableFuture<List<StayTransaction>> staysF = CompletableFuture.supplyAsync(() ->
                hotelClient.fetchStays(customerId, from, to));
        CompletableFuture<List<ReservationTransaction>> resF = CompletableFuture.supplyAsync(() ->
                restaurantClient.fetchReservations(customerId, from, to));
        CompletableFuture<List<CasinoTransaction>> casF = CompletableFuture.supplyAsync(() ->
                casinoClient.fetchCasinoTxns(customerId, from, to));

        CompletableFuture.allOf(staysF, resF, casF).join();

        List<StayTransaction> stays = staysF.join();
        List<ReservationTransaction> reservations = resF.join();
        List<CasinoTransaction> casinos = casF.join();

        Breakdown bd = calculator.calculateBreakdown(stays, reservations, casinos, breakdown);

        RewardsResponse resp = new RewardsResponse();
        resp.setCustomerId(customerId);
        resp.setFrom(from);
        resp.setTo(to);
        resp.setBreakdown(bd);
        resp.setTotalPoints(bd.getTotalPoints());
        resp.setCalculationTimestamp(Instant.now());
        log.debug("calculated rewards for {} => {}", customerId, resp.getTotalPoints());
        return resp;
    }
}
