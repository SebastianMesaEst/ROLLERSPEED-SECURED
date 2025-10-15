package com.rollerspeed.security;

import java.io.IOException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpServletResponseWrapper;

@Component
public class RequestResponseLoggingFilter extends OncePerRequestFilter {
    private static final Logger log = LoggerFactory.getLogger(RequestResponseLoggingFilter.class);

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws IOException, ServletException {
        String uri = request.getRequestURI();
        String method = request.getMethod();
        String sessionId = request.getRequestedSessionId();
        Object principal = request.getUserPrincipal();
        log.info("REQUEST -> method={} uri={} sessionId={} principal={}", method, uri, sessionId, principal);

        HttpServletResponseWrapper wrapped = new HttpServletResponseWrapper(response) {
            @Override
            public void sendRedirect(String location) throws IOException {
                log.info("SEND_REDIRECT -> from {} to {} (session={})", uri, location, request.getRequestedSessionId());
                super.sendRedirect(location);
            }
        };

        filterChain.doFilter(request, wrapped);

        int status = wrapped.getStatus();
        String loc = wrapped.getHeader("Location");
        log.info("RESPONSE <- method={} uri={} status={} location={}", method, uri, status, loc);
    }
}
