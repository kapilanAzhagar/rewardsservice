package com.krelixir.rewardsservice.model;

import java.time.LocalDate;
public record CasinoTransaction(String txnId, String customerId, LocalDate txnDate, double amount) {

}