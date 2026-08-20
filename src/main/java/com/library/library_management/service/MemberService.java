package com.library.library_management.service;

import com.library.library_management.dto.MemberRequest;
import com.library.library_management.dto.MemberResponse;
import com.library.library_management.entity.Member;
import com.library.library_management.exception.MemberNotFoundException;
import com.library.library_management.repository.MemberRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MemberService {

    private final MemberRepository memberRepository;

    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    // CREATE MEMBER
    public MemberResponse createMember(MemberRequest request) {

        Member member = new Member(
                request.getFullName(),
                request.getEmail()
        );

        Member savedMember = memberRepository.save(member);

        return new MemberResponse(
                savedMember.getId(),
                savedMember.getFullName(),
                savedMember.getEmail()
        );
    }

    // GET MEMBER BY ID
    public MemberResponse getMemberById(Long id) {

        Member member = memberRepository.findById(id)
                .orElseThrow(() ->
                        new MemberNotFoundException("Member not found"));

        return new MemberResponse(
                member.getId(),
                member.getFullName(),
                member.getEmail()
        );
    }

    // GET ALL MEMBERS
    public List<MemberResponse> getAllMembers() {

        return memberRepository.findAll()
                .stream()
                .map(member -> new MemberResponse(
                        member.getId(),
                        member.getFullName(),
                        member.getEmail()
                ))
                .toList();
    }
}