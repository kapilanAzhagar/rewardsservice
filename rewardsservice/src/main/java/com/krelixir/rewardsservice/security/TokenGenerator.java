package com.krelixir.rewardsservice.security;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class TokenGenerator implements CommandLineRunner {

    private final JwtUtil jwtUtil;

    public TokenGenerator(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Override
    public void run(String... args) {
        // Prints a dev token on startup for convenience
        String token = jwtUtil.generate("local-user", 3600*24);
        System.out.println("==== DEV JWT (valid 24h) ====\n" + token + "\n=============================");
    }
}
