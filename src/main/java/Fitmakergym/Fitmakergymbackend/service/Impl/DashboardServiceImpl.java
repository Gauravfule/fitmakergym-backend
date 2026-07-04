package Fitmakergym.Fitmakergymbackend.service.Impl;

import Fitmakergym.Fitmakergymbackend.dto.response.*;
import Fitmakergym.Fitmakergymbackend.entity.*;
import Fitmakergym.Fitmakergymbackend.repository.*;

import Fitmakergym.Fitmakergymbackend.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Month;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DashboardServiceImpl implements DashboardService {

    private final MemberRepository memberRepository;
    private final CoachRepository coachRepository;
    private final EquipmentRepository equipmentRepository;
    private final RevenueRepository revenueRepository;

    @Override
    public DashboardResponse getDashboardData() {

        DashboardResponse response =
                new DashboardResponse();

        // Cards
        response.setTotalMembers(
                memberRepository.count());

        response.setTotalCoaches(
                coachRepository.count());

        response.setTotalEquipment(
                equipmentRepository.count());

        double totalRevenue =
                revenueRepository.findAll()
                        .stream()
                        .mapToDouble(Revenue::getAmount)
                        .sum();

        response.setTotalRevenue(
                totalRevenue);



        // Recent Members
        List<Member> recentMembers =
                memberRepository.findAll()
                        .stream()
                        .sorted(
                                Comparator.comparing(
                                        Member::getJoiningDate
                                ).reversed()
                        )
                        .limit(5)
                        .toList();

        response.setRecentMembers(
                recentMembers);

        // Plan Distribution

        Map<String, Long> plans =
                memberRepository.findAll()
                        .stream()
                        .collect(
                                Collectors.groupingBy(
                                        Member::getMembershipPlan,
                                        Collectors.counting()
                                )
                        );

        response.setPlanDistribution(
                plans);

        // Monthly Revenue

        Map<String, Double> monthlyRevenue =
                revenueRepository.findAll()
                        .stream()
                        .collect(
                                Collectors.groupingBy(
                                        r -> r.getPaymentDate()
                                                .getMonth()
                                                .toString(),
                                        Collectors.summingDouble(
                                                Revenue::getAmount
                                        )
                                )
                        );

        List<MonthlyRevenueResponse> revenueList =
                monthlyRevenue.entrySet()
                        .stream()
                        .map(e ->
                                new MonthlyRevenueResponse(
                                        e.getKey(),
                                        e.getValue()
                                ))
                        .toList();

        response.setMonthlyRevenue(
                revenueList);

        return response;
    }
}