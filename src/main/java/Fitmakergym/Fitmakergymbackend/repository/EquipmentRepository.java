package Fitmakergym.Fitmakergymbackend.repository;

import Fitmakergym.Fitmakergymbackend.entity.Equipment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface EquipmentRepository extends JpaRepository<Equipment,Long> {

}
