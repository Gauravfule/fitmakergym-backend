package Fitmakergym.Fitmakergymbackend.service.Impl;

import Fitmakergym.Fitmakergymbackend.entity.Coach;
import Fitmakergym.Fitmakergymbackend.entity.Equipment;
import Fitmakergym.Fitmakergymbackend.repository.CoachRepository;
import Fitmakergym.Fitmakergymbackend.service.CoachService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CoachServiceImpl implements CoachService {

    private final CoachRepository coachRepository;

    @Override
    public Coach addCoach(Coach coach) {

        if (coachRepository.existsByEmail(coach.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        return coachRepository.save(coach);
    }


    @Override
    public List<Coach> getAllCoaches() {
        return coachRepository.findAll();
    }

    @Override
    public void deleteCoach(Long id) {
        coachRepository.deleteById(id);
    }

    @Override
    public Coach getCoachById(Long id) {
        return coachRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Coach not found"));
    }

    @Override
    public Coach updateCoach(Long id, Coach coach) {

        Coach existing = getCoachById(id);

        // ✅ Prevent duplicate email
        if (!existing.getEmail().equals(coach.getEmail()) &&
                coachRepository.existsByEmail(coach.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        existing.setName(coach.getName());
        existing.setEmail(coach.getEmail());
        existing.setPhone(coach.getPhone());
        existing.setSpecialization(coach.getSpecialization());
        existing.setExperience(coach.getExperience());
        existing.setRating(coach.getRating());
        existing.setBio(coach.getBio());

        return coachRepository.save(existing);
    }
}