package com.pragmaticswe.Spring.security.controller;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@RestController
public class SampleController {

    @Component
    public class CustomFilter extends OncePerRequestFilter {

        @Override
        protected void doFilterInternal(HttpServletRequest request,
                                        HttpServletResponse response,
                                        FilterChain filterChain)
                throws ServletException, IOException {

            System.out.println("Before Controller");

            filterChain.doFilter(request, response);

            System.out.println("After Controller");
        }
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello";
    }

    @GetMapping("/whoami")
    @PreAuthorize("hasRole('ADMIN')")
    public String whoami(Authentication authentication) {
        System.out.println(authentication);
        return authentication.getName();
    }
}
