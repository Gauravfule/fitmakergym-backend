package Fitmakergym.Fitmakergymbackend.service;

import Fitmakergym.Fitmakergymbackend.dto.request.MemberRequest;
import Fitmakergym.Fitmakergymbackend.entity.Member;

import java.util.List;

public interface MemberService {
    Member registerMember(MemberRequest request);
    List<Member> getAllMembers();
    List<Member> searchMembersByName(String name);
    Member getMemberByEmail(String email);
    void deleteMember(Long id);
    void joinPlan(String email, String planName);
}
