package Fitmakergym.Fitmakergymbackend.service.Impl;

import Fitmakergym.Fitmakergymbackend.dto.request.MemberRequest;
import Fitmakergym.Fitmakergymbackend.entity.Member;
import Fitmakergym.Fitmakergymbackend.repository.MemberRepository;
import Fitmakergym.Fitmakergymbackend.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MemberServiceImpl implements MemberService {

    private final MemberRepository memberRepository;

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

        return memberRepository.save(member);
    }
    @Override
    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }
    @Override
    public List<Member> searchMembersByName(String name) {
        return memberRepository.findByNameContainingIgnoreCase(name);
    }

}