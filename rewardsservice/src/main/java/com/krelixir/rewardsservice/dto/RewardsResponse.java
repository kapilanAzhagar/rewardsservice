package com.krelixir.rewardsservice.dto;

import java.time.Instant;
import java.time.LocalDate;
public class RewardsResponse {
    private String customerId;
    private LocalDate from;
    private LocalDate to;
    private int totalPoints;
    private Breakdown breakdown;
    private Instant calculationTimestamp;
    // getters/setters ...

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public LocalDate getFrom() {
        return from;
    }

    public void setFrom(LocalDate from) {
        this.from = from;
    }

    public LocalDate getTo() {
        return to;
    }

    public void setTo(LocalDate to) {
        this.to = to;
    }

    public int getTotalPoints() {
        return totalPoints;
    }

    public void setTotalPoints(int totalPoints) {
        this.totalPoints = totalPoints;
    }

    public Breakdown getBreakdown() {
        return breakdown;
    }

    public void setBreakdown(Breakdown breakdown) {
        this.breakdown = breakdown;
    }

    public Instant getCalculationTimestamp() {
        return calculationTimestamp;
    }

    public void setCalculationTimestamp(Instant calculationTimestamp) {
        this.calculationTimestamp = calculationTimestamp;
    }
}

