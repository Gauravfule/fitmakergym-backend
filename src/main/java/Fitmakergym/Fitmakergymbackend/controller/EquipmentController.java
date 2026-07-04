package Fitmakergym.Fitmakergymbackend.controller;

import Fitmakergym.Fitmakergymbackend.dto.request.EquipmentRequest;
import Fitmakergym.Fitmakergymbackend.entity.Equipment;
import Fitmakergym.Fitmakergymbackend.service.EquipmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/equipment")
@RequiredArgsConstructor
public class EquipmentController {

    private final EquipmentService equipmentService;

    // ✅ ADD EQUIPMENT WITH DTO + IMAGE
    @PostMapping(consumes = "multipart/form-data")
    public Equipment addEquipment(
            @RequestPart("data") String data,
            @RequestPart(value = "image", required = false) MultipartFile file
    ) {
        try {

            ObjectMapper mapper = new ObjectMapper();
            EquipmentRequest request = mapper.readValue(data, EquipmentRequest.class);

            int qty = Integer.parseInt(request.getQuantity());
            LocalDate date = LocalDate.parse(request.getPurchaseDate());

            String imageUrl = null;

            if (file != null && !file.isEmpty()) {
                String uploadDir = System.getProperty("user.dir") + "/uploads/";
                File dir = new File(uploadDir);
                if (!dir.exists()) dir.mkdirs();

                String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
                file.transferTo(new File(uploadDir + fileName));

                imageUrl = "http://localhost:8081/uploads/" + fileName;
            }

            Equipment equipment = Equipment.builder()
                    .name(request.getName())
                    .category(request.getCategory())
                    .quantity(qty)
                    .purchaseDate(date)
                    .condition(request.getCondition())
                    .imageUrl(imageUrl)
                    .build();

            return equipmentService.addEquipment(equipment);

        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    // ✅ GET ALL
    @GetMapping
    public List<Equipment> getAllEquipment() {
        return equipmentService.getAllEquipment();
    }

    // ✅ DELETE
    @DeleteMapping("/{id}")
    public String deleteEquipment(@PathVariable Long id) {
        equipmentService.deleteEquipment(id);
        return "Deleted Successfully";
    }
}