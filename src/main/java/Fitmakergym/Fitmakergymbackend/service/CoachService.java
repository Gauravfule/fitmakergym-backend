package Fitmakergym.Fitmakergymbackend.service;

import Fitmakergym.Fitmakergymbackend.entity.Coach;

import java.util.List;

public interface CoachService {

    Coach addCoach(Coach coach);

    List<Coach> getAllCoaches();

    void deleteCoach(Long id);

    Coach getCoachById(Long id);

    Coach updateCoach(Long id, Coach coach);
}