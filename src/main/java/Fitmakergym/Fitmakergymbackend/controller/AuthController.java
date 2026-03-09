package Fitmakergym.Fitmakergymbackend.controller;

import Fitmakergym.Fitmakergymbackend.dto.request.ChangePasswordRequest;
import Fitmakergym.Fitmakergymbackend.dto.request.LoginRequest;
import Fitmakergym.Fitmakergymbackend.dto.request.ProfileRequest;
import Fitmakergym.Fitmakergymbackend.dto.request.RegisterRequest;
import Fitmakergym.Fitmakergymbackend.entity.User;
import Fitmakergym.Fitmakergymbackend.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        return ResponseEntity.ok(authService.register(request));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }
    @GetMapping("/admin/profile")
    public ResponseEntity<?> getProfile(Principal principal) {

        if (principal == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("User not authenticated");
        }

        return ResponseEntity.ok(authService.getProfile(principal.getName()));
    }
    @PutMapping("/admin/profile")
    public ResponseEntity<String> updateProfile(
            @RequestBody ProfileRequest request
    ) {
        authService.updateProfile("admin@fitmaker.com", request);
        return ResponseEntity.ok("Profile updated successfully");
    }
    @PutMapping("/admin/change-password")
    public ResponseEntity<String> changePassword(
            @RequestParam String email,
            @RequestBody ChangePasswordRequest request
    ) {
        authService.changePassword(email, request);
        return ResponseEntity.ok("Password updated successfully");
    }

}