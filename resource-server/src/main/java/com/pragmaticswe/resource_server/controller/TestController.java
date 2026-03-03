package com.pragmaticswe.resource_server.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/secure")
    public String secure(Authentication authentication) {
        Jwt jwt = (Jwt) authentication.getPrincipal();
        return "Token subject: " + jwt.getSubject();
    }
}
