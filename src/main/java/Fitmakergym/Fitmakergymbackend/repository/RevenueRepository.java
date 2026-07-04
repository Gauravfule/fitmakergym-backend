package Fitmakergym.Fitmakergymbackend.repository;

import Fitmakergym.Fitmakergymbackend.entity.Revenue;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RevenueRepository extends JpaRepository<Revenue, Long> {
    List<Revenue> findAll();
}