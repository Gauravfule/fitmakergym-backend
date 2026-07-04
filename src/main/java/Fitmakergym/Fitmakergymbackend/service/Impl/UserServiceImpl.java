//package Fitmakergym.Fitmakergymbackend.service.Impl;
//
//
//import Fitmakergym.Fitmakergymbackend.dto.request.UserProfileUpdateRequest;
//import Fitmakergym.Fitmakergymbackend.dto.response.UserProfileResponse;
//import Fitmakergym.Fitmakergymbackend.entity.User;
//import Fitmakergym.Fitmakergymbackend.repository.UserRepository;
//import Fitmakergym.Fitmakergymbackend.service.UserService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.stereotype.Service;
//
//@Service
//@RequiredArgsConstructor
//public class UserServiceImpl implements UserService {
//
//    private final UserRepository userRepository;
//    private final PasswordEncoder passwordEncoder;
//
//    @Override
//    public UserProfileResponse getProfile(String email) {
//
//        User user = userRepository.findByEmail(email)
//                .orElseThrow(() -> new RuntimeException("User not found"));
//
//        return mapToDto(user);
//    }
//
//    @Override
//    public UserProfileResponse updateProfile(String email, UserProfileUpdateRequest dto) {
//
//        User user = userRepository.findByEmail(email)
//                .orElseThrow(() -> new RuntimeException("User not found"));
//
//        user.setName(dto.getName());
//        user.setPhoneNo(dto.getPhoneNo());
//        user.setProfileImage(dto.getProfileImage());
//
//        if (dto.getPassword() != null && !dto.getPassword().isEmpty()) {
//            user.setPassword(passwordEncoder.encode(dto.getPassword()));
//        }
//
//        User updatedUser = userRepository.save(user);
//
//        return mapToDto(updatedUser);
//    }
//
//    private UserProfileResponse mapToDto(User user) {
//
//        return UserProfileResponse.builder()
//                .id(user.getId())
//                .name(user.getName())
//                .email(user.getEmail())
//                .phoneNo(user.getPhoneNo())
//                .role(user.getRole())
//                .profileImage(user.getProfileImage())
//                .build();
//    }
//}