//package Fitmakergym.Fitmakergymbackend.controller;
//
//import Fitmakergym.Fitmakergymbackend.dto.request.UserProfileUpdateRequest;
//import Fitmakergym.Fitmakergymbackend.dto.response.UserProfileResponse;
//import Fitmakergym.Fitmakergymbackend.service.UserService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.security.core.Authentication;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/api/user")
//@RequiredArgsConstructor
//@CrossOrigin(origins = "*")
//public class UserController {
//
//    private final UserService userService;
//
//    @GetMapping("/profile")
//    public UserProfileResponse getProfile(Authentication authentication) {
//
//        String email = authentication.getName();
//
//        return userService.getProfile(email);
//    }
//
//    @PutMapping("/profile")
//    public UserProfileResponse updateProfile(
//            Authentication authentication,
//            @RequestBody UserProfileUpdateRequest dto
//    ) {
//
//        String email = authentication.getName();
//
//        return userService.updateProfile(email, dto);
//    }
//}
