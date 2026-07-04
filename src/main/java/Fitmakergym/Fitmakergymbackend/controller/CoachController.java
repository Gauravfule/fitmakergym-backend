package Fitmakergym.Fitmakergymbackend.controller;

import Fitmakergym.Fitmakergymbackend.dto.request.CoachRequest;
import Fitmakergym.Fitmakergymbackend.entity.Coach;
import Fitmakergym.Fitmakergymbackend.service.CoachService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/coaches")
@RequiredArgsConstructor
public class CoachController {

    private final CoachService coachService;

    @PostMapping
    public ResponseEntity<?> addCoach(
            @RequestParam("name") String name,
            @RequestParam("email") String email,
            @RequestParam("phone") String phone,
            @RequestParam("specialization") String specialization,
            @RequestParam("experience") String experience,
            @RequestParam("rating") String rating,
            @RequestParam("bio") String bio,
            @RequestParam(value = "image", required = false) MultipartFile file
    ) {
        try {

            int exp = Integer.parseInt(experience);
            double rate = Double.parseDouble(rating);

            String imageUrl = null;

            if (file != null && !file.isEmpty()) {

                String uploadDir = System.getProperty("user.dir") + "/uploads/";
                File dir = new File(uploadDir);

                if (!dir.exists()) dir.mkdirs();

                String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
                String filePath = uploadDir + fileName;

                file.transferTo(new File(filePath));

                imageUrl = "http://localhost:8081/uploads/" + fileName;
            }

            Coach coach = Coach.builder()
                    .name(name)
                    .email(email)
                    .phone(phone)
                    .specialization(specialization)
                    .experience(exp)
                    .rating(rate)
                    .bio(bio)
                    .imageUrl(imageUrl)
                    .build();

            return ResponseEntity.ok(coachService.addCoach(coach));

        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<List<Coach>> getAllCoaches() {
        return ResponseEntity.ok(coachService.getAllCoaches());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCoach(@PathVariable Long id) {
        coachService.deleteCoach(id);
        return ResponseEntity.ok("Coach deleted successfully");
    }

    @GetMapping("/{id}")
    public ResponseEntity<Coach> getCoach(@PathVariable Long id) {
        return ResponseEntity.ok(coachService.getCoachById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Coach> updateCoach(
            @PathVariable Long id,
            @RequestBody CoachRequest request
    ) {

        Coach coach = Coach.builder()
                .name(request.getName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .specialization(request.getSpecialization())
                .experience(request.getExperience())
                .rating(request.getRating())
                .bio(request.getBio())
                .build();

        return ResponseEntity.ok(coachService.updateCoach(id, coach));
    }
}