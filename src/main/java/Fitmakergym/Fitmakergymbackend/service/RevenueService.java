package Fitmakergym.Fitmakergymbackend.service;

import Fitmakergym.Fitmakergymbackend.entity.Revenue;

import java.util.List;

public interface RevenueService {

    Revenue saveRevenue(Revenue revenue);

    List<Revenue> getAllRevenue();
}