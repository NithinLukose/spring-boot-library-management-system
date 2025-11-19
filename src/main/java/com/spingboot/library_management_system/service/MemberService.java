package com.spingboot.library_management_system.service;

import com.spingboot.library_management_system.entity.Member;
import com.spingboot.library_management_system.repository.MemberRepository;
import org.springframework.stereotype.Service;

@Service
public class MemberService {

    private MemberRepository memberRepository;

    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    public Member saveMember(Member member) {
        return memberRepository.save(member);
    }
}
