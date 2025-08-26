package com.krelixir.rewardsservice.controller;

import com.krelixir.rewardsservice.dto.RewardsResponse;
import com.krelixir.rewardsservice.service.RewardsService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/v1/rewards")
public class RewardsController {

    private final RewardsService rewardsService;

    public RewardsController(RewardsService rewardsService){
        this.rewardsService = rewardsService;
    }

    @GetMapping("/{customerId}")
    public ResponseEntity<RewardsResponse> getRewards(
            @PathVariable String customerId,
            @RequestParam(required = false) @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam(required = false) @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate to,
            @RequestParam(defaultValue = "true") boolean breakdown
    ) {
        if (to == null) to = LocalDate.now();
        if (from == null) from = to.minusDays(90);

        RewardsResponse resp = rewardsService.calculateRewards(customerId, from, to, breakdown);
        return ResponseEntity.ok(resp);
    }
}

