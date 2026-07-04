package Fitmakergym.Fitmakergymbackend.service.Impl;

import Fitmakergym.Fitmakergymbackend.dto.request.MemberRequest;
import Fitmakergym.Fitmakergymbackend.entity.Member;
import Fitmakergym.Fitmakergymbackend.repository.MemberRepository;
import Fitmakergym.Fitmakergymbackend.service.MemberService;
import Fitmakergym.Fitmakergymbackend.entity.Revenue;
import Fitmakergym.Fitmakergymbackend.repository.RevenueRepository;
import Fitmakergym.Fitmakergymbackend.repository.UserRepository;
import Fitmakergym.Fitmakergymbackend.entity.User;

import Fitmakergym.Fitmakergymbackend.entity.Plan;
import Fitmakergym.Fitmakergymbackend.repository.PlanRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MemberServiceImpl implements MemberService {

    private final MemberRepository memberRepository;
    private final RevenueRepository revenueRepository;
    private final UserRepository userRepository;
    private final PlanRepository planRepository;

    @Override
    public Member registerMember(MemberRequest request) {

        Member member = Member.builder()
                .name(request.getName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .membershipPlan(request.getMembershipPlan())
                .joiningDate(request.getJoiningDate())
                .status(request.getStatus())
                .build();

        Member savedMember = memberRepository.save(member);
        double amount = 0;

        if(savedMember.getMembershipPlan().equalsIgnoreCase("Basic")){
            amount = 1000;
        }
        else if(savedMember.getMembershipPlan().equalsIgnoreCase("Standard")){
            amount = 2000;
        }
        else if(savedMember.getMembershipPlan().equalsIgnoreCase("Premium")){
            amount = 3000;
        }

        Revenue revenue = Revenue.builder()

                .memberName(savedMember.getName())
                .membershipPlan(savedMember.getMembershipPlan())
                .amount(amount)
                .paymentDate(savedMember.getJoiningDate())
                .build();
        revenueRepository.save(revenue);
        return savedMember;
    }
    @Override
    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }
    @Override
    public List<Member> searchMembersByName(String name) {
        return memberRepository.findByNameContainingIgnoreCase(name);
    }
    @Override
    public Member getMemberByEmail(String email) {

        return memberRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("Member not found"));
    }
    @Override
    public void deleteMember(Long id) {

        if (!memberRepository.existsById(id)) {
            throw new RuntimeException("Member not found");
        }

        memberRepository.deleteById(id);
    }
    @Override
    public void joinPlan(String email, String planName) {

        Member member =
                memberRepository.findByEmail(email)
                        .orElse(null);

        // First time joining
        if (member == null) {

            User user =
                    userRepository.findByEmail(email)
                            .orElseThrow(() ->
                                    new RuntimeException("User not found"));

            member = Member.builder()
                    .name(user.getName())
                    .email(user.getEmail())
                    .phone(user.getPhoneNo())
                    .membershipPlan(planName)
                    .joiningDate(LocalDate.now())
                    .status("Active")
                    .build();

        }
        // Existing member upgrading/changing plan
        else {

            member.setMembershipPlan(planName);
            member.setJoiningDate(LocalDate.now());
            member.setStatus("Active");
        }

        memberRepository.save(member);

        double amount = getPlanAmount(planName);
        
        Revenue revenue = Revenue.builder()
                .memberName(member.getName())
                .membershipPlan(planName)
                .amount(amount)
                .paymentDate(LocalDate.now())
                .build();

        revenueRepository.save(revenue);
    }
    private double getPlanAmount(String planName) {

        switch (planName.toUpperCase()) {

            case "BEGINNER PLAN":
                return 999;

            case "INTERMEDIATE PLAN":
                return 1499;

            case "ADVANCED PLAN":
                return 2499;

            case "CUSTOM PLAN":
                return 2999;

            default:
                return 0;
        }
    }
}