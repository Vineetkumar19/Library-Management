package com.library.library_management.controller;

import com.library.library_management.dto.MemberRequest;
import com.library.library_management.dto.MemberResponse;
import com.library.library_management.service.MemberService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/members")
public class MemberController {

    private final MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    // CREATE MEMBER
    @PostMapping
    public MemberResponse createMember(
           @Valid @RequestBody MemberRequest request) {

        return memberService.createMember(request);
    }

    // GET MEMBER BY ID
    @GetMapping("/{id}")
    public MemberResponse getMemberById(
            @PathVariable Long id) {

        return memberService.getMemberById(id);
    }

    // GET ALL MEMBERS
    @GetMapping
    public List<MemberResponse> getAllMembers() {

        return memberService.getAllMembers();
    }
}