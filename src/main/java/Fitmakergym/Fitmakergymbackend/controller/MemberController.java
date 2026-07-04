package Fitmakergym.Fitmakergymbackend.controller;

import Fitmakergym.Fitmakergymbackend.dto.request.JoinPlanRequest;
import Fitmakergym.Fitmakergymbackend.dto.request.MemberRequest;
import Fitmakergym.Fitmakergymbackend.entity.Member;
import Fitmakergym.Fitmakergymbackend.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/members")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class MemberController {

    private final MemberService memberService;

    @PostMapping("/join")
    public ResponseEntity<String> joinGym(@RequestBody MemberRequest request) {

        memberService.registerMember(request);

        return ResponseEntity.ok("JOIN FITMAKER GYM successfully. Thank you!");
    }
    // ✅ GET ALL MEMBERS
    @GetMapping("/all")
    public ResponseEntity<List<Member>> getAllMembers() {
        return ResponseEntity.ok(memberService.getAllMembers());
    }
    @GetMapping("/search")
    public ResponseEntity<List<Member>> searchMembers(@RequestParam String name) {
        return ResponseEntity.ok(
                memberService.searchMembersByName(name)
        );
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteMember(
            @PathVariable Long id
    ) {

        memberService.deleteMember(id);

        return ResponseEntity.ok(
                "Member deleted successfully"
        );
    }
    @GetMapping("/email")
    public ResponseEntity<Member> getMemberByEmail(
            @RequestParam String email
    ) {

        return ResponseEntity.ok(
                memberService.getMemberByEmail(email)
        );
    }
    @PostMapping("/join-plan")
    public ResponseEntity<String> joinPlan(
            @RequestBody JoinPlanRequest request
    ) {

        memberService.joinPlan(
                request.getEmail(),
                request.getPlanName()
        );

        return ResponseEntity.ok(
                "Membership activated successfully"
        );
    }
}