package Fitmakergym.Fitmakergymbackend.service;

import Fitmakergym.Fitmakergymbackend.entity.Equipment;

import java.util.List;

public interface EquipmentService {
    Equipment addEquipment(Equipment equipment);

    List<Equipment> getAllEquipment();

    void deleteEquipment(Long id);
}
