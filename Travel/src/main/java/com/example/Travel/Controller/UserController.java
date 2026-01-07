package com.example.Travel.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @GetMapping("/api/users/test")
    public ResponseEntity<?> testEndpoint(Authentication authentication) {
        // authentication will have your logged-in user
        if (authentication == null) {
            return ResponseEntity.status(401).body("Unauthorized");
        }

        return ResponseEntity.ok("Authenticated user: " + authentication.getName());
    }
}
