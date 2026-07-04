package Fitmakergym.Fitmakergymbackend.service;

import Fitmakergym.Fitmakergymbackend.dto.request.ChangePasswordRequest;
import Fitmakergym.Fitmakergymbackend.dto.request.LoginRequest;
import Fitmakergym.Fitmakergymbackend.dto.request.ProfileRequest;
import Fitmakergym.Fitmakergymbackend.dto.request.RegisterRequest;
import Fitmakergym.Fitmakergymbackend.dto.response.AuthResponse;
import Fitmakergym.Fitmakergymbackend.entity.User;
import org.springframework.web.multipart.MultipartFile;

public interface AuthService {

    AuthResponse register(
            String name,
            String email,
            String phoneNo,
            String password,
            String confirmPassword,
            MultipartFile image
    );

    AuthResponse login(LoginRequest request);
    User getProfile(String email);
    void updateProfile(String email, ProfileRequest request);
    void changePassword(String email, ChangePasswordRequest request);
}