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
import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;

    @Override
    public AuthResponse register(
            String name,
            String email,
            String phoneNo,
            String password,
            String confirmPassword,
            MultipartFile image
    ) {

        if (!password.equals(confirmPassword)) {
            throw new RuntimeException("Passwords do not match");
        }

        if (userRepository.existsByEmail(email)) {
            throw new RuntimeException("Email already exists");
        }

        if (userRepository.existsByPhoneNo(phoneNo)) {
            throw new RuntimeException("Phone number already exists");
        }

        // 👇 ADD THIS BLOCK HERE
        String imageUrl = null;

        try {

            if (image != null && !image.isEmpty()) {

                String uploadDir =
                        System.getProperty("user.dir")
                                + "/uploads/";

                File dir = new File(uploadDir);

                if (!dir.exists()) {
                    dir.mkdirs();
                }

                String fileName =
                        UUID.randomUUID()
                                + "_"
                                + image.getOriginalFilename();

                image.transferTo(
                        new File(uploadDir + fileName)
                );

                imageUrl =
                        "http://localhost:8081/uploads/"
                                + fileName;
            }

        } catch (Exception e) {
            throw new RuntimeException("Image upload failed");
        }

        // 👇 KEEP User creation below this
        User user = new User();

        user.setName(name);
        user.setEmail(email);
        user.setPhoneNo(phoneNo);

        user.setPassword(
                passwordEncoder.encode(password)
        );

        // 👇 SAVE IMAGE URL
        user.setProfileImage(imageUrl);

        user.setRole("USER");

        userRepository.save(user);

        return new AuthResponse(
                "User registered successfully",
                "USER"
        );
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

        AuthResponse response = new AuthResponse(
                "Login successful",
                user.getRole()
        );

        response.setName(user.getName());
        response.setEmail(user.getEmail());
        response.setPhone(user.getPhoneNo());
        response.setProfileImage(user.getProfileImage());

        return response;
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
        if (request.getProfileImage() != null) {
            user.setProfileImage(request.getProfileImage());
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