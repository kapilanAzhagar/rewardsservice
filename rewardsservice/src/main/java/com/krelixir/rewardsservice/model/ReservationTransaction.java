package com.krelixir.rewardsservice.model;

import java.time.LocalDate;
public record ReservationTransaction(String reservationId, String customerId, LocalDate reservationDate) {

}

