package Fitmakergym.Fitmakergymbackend.service.Impl;

import Fitmakergym.Fitmakergymbackend.entity.Revenue;
import Fitmakergym.Fitmakergymbackend.repository.RevenueRepository;
import Fitmakergym.Fitmakergymbackend.service.RevenueService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RevenueServiceImpl implements RevenueService {

    private final RevenueRepository revenueRepository;

    @Override
    public Revenue saveRevenue(Revenue revenue) {
        return revenueRepository.save(revenue);
    }

    @Override
    public List<Revenue> getAllRevenue() {
        return revenueRepository.findAll();
    }
}