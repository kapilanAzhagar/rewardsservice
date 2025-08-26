package com.krelixir.rewardsservice.security;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import org.slf4j.MDC;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;
import java.util.UUID;

public class JwtAuthFilter extends OncePerRequestFilter {

    private final JwtUtil jwtUtil;

    public JwtAuthFilter(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest req, HttpServletResponse resp, FilterChain chain)
            throws ServletException, IOException {
        // set requestId
        String reqId = req.getHeader("X-Request-ID");
        if (reqId == null) reqId = UUID.randomUUID().toString();
        MDC.put("requestId", reqId);

        try {
            String ah = req.getHeader(HttpHeaders.AUTHORIZATION);
            if (ah != null && ah.startsWith("Bearer ")) {
                String token = ah.substring(7);
                try {
                    Jws<Claims> claims = jwtUtil.parse(token);
                    String sub = claims.getBody().getSubject();
                    // set simple authentication (roles omitted for brevity)
                    UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(sub, null, Collections.emptyList());
                    SecurityContextHolder.getContext().setAuthentication(auth);
                } catch (Exception e) {
                    resp.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                    resp.getWriter().write("Invalid token");
                    return;
                }
            } else {
                // no token — it's allowed? We require token for API endpoints below via SecurityConfig
            }
            chain.doFilter(req, resp);
        } finally {
            MDC.clear();
        }
    }
}
