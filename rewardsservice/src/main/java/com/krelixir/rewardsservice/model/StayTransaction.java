package com.krelixir.rewardsservice.model;

import java.time.LocalDate;
public record StayTransaction(String stayId, String customerId, LocalDate checkIn, int nights) {

}

