package Fitmakergym.Fitmakergymbackend.service;

import Fitmakergym.Fitmakergymbackend.dto.request.ChangePasswordRequest;
import Fitmakergym.Fitmakergymbackend.dto.request.LoginRequest;
import Fitmakergym.Fitmakergymbackend.dto.request.ProfileRequest;
import Fitmakergym.Fitmakergymbackend.dto.request.RegisterRequest;
import Fitmakergym.Fitmakergymbackend.dto.response.AuthResponse;
import Fitmakergym.Fitmakergymbackend.entity.User;

public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);
    User getProfile(String email);
    void updateProfile(String email, ProfileRequest request);
    void changePassword(String email, ChangePasswordRequest request);
}