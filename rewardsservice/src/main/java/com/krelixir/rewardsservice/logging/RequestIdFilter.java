package com.krelixir.rewardsservice.logging;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.UUID;

@Component
public class RequestIdFilter extends OncePerRequestFilter {
    @Override
    protected void doFilterInternal(HttpServletRequest req, HttpServletResponse resp, FilterChain chain)
            throws ServletException, IOException {
        String reqId = req.getHeader("X-Request-ID");
        if (reqId == null) reqId = UUID.randomUUID().toString();
        MDC.put("requestId", reqId);
        try {
            chain.doFilter(req, resp);
        } finally {
            MDC.remove("requestId");
        }
    }
}
