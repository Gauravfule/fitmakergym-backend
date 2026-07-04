package Fitmakergym.Fitmakergymbackend.repository;

import Fitmakergym.Fitmakergymbackend.entity.Coach;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface CoachRepository extends JpaRepository<Coach, Long> {

    boolean existsByEmail(String email);


}