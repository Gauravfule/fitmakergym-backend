package Fitmakergym.Fitmakergymbackend.service.Impl;

import Fitmakergym.Fitmakergymbackend.dto.response.DietResponse;
import Fitmakergym.Fitmakergymbackend.service.FitnessService;
import org.springframework.stereotype.Service;

@Service
public class FitnessServiceImpl implements FitnessService {

    public DietResponse calculateDiet(double height, double weight) {
        double bmi = weight / (height * height);

        if (bmi < 18.5)
            return new DietResponse("Underweight", "High protein & calorie diet");

        if (bmi < 25)
            return new DietResponse("Normal", "Balanced diet");

        return new DietResponse("Overweight", "Low carb & fat burn diet");
    }
}
