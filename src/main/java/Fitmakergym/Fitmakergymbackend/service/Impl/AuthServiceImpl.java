package Fitmakergym.Fitmakergymbackend.service.Impl;

import Fitmakergym.Fitmakergymbackend.dto.request.ChangePasswordRequest;
import Fitmakergym.Fitmakergymbackend.dto.request.LoginRequest;
import Fitmakergym.Fitmakergymbackend.dto.request.ProfileRequest;
import Fitmakergym.Fitmakergymbackend.dto.request.RegisterRequest;
import Fitmakergym.Fitmakergymbackend.dto.response.AuthResponse;
import Fitmakergym.Fitmakergymbackend.entity.User;
import Fitmakergym.Fitmakergymbackend.repository.UserRepository;
import Fitmakergym.Fitmakergymbackend.config.JwtTokenProvider;
import Fitmakergym.Fitmakergymbackend.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;

    @Override
    public AuthResponse register(RegisterRequest request) {

        if (!request.getPassword().equals(request.getConfirmPassword())) {
            throw new RuntimeException("Passwords do not match");
        }

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPhoneNo(request.getPhoneNo());

        // 🔐 VERY IMPORTANT — ENCODE PASSWORD
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        user.setRole("USER");

        userRepository.save(user);

        return new AuthResponse("User registered successfully","USER");
    }

    @Override
    public AuthResponse login(LoginRequest request) {

        // 🔥 Static Admin Login
//        if (request.getEmail().equals("admin@fitmaker.com") &&
//                request.getPassword().equals("admin123")) {
//
//            return new AuthResponse("ADMIN login successful","ADMIN");
//        }

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        boolean isMatch = passwordEncoder.matches(
                request.getPassword(),
                user.getPassword()
        );

        if (!isMatch) {
            throw new RuntimeException("Invalid password");
        }

        return new AuthResponse("Login successful",user.getRole());
    }

    @Override
    public User getProfile(String email) {

        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
    @Override
    public void updateProfile(String email, ProfileRequest request) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (request.getName() != null) {
            user.setName(request.getName());
        }

        if (request.getPhoneNo() != null) {
            user.setPhoneNo(request.getPhoneNo());
        }

        userRepository.save(user);
    }
    @Override
    public void changePassword(String email, ChangePasswordRequest request) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Check current password
        if (!passwordEncoder.matches(request.getCurrentPassword(), user.getPassword())) {
            throw new RuntimeException("Current password is incorrect");
        }

        // Check new password match
        if (!request.getNewPassword().equals(request.getConfirmPassword())) {
            throw new RuntimeException("New passwords do not match");
        }

        // Encode new password
        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);
    }
}