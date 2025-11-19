package com.spingboot.library_management_system.service;

import com.spingboot.library_management_system.dto.request.RegisterRequestDTO;
import com.spingboot.library_management_system.entity.Member;
import com.spingboot.library_management_system.exception.MemberException.EmailAlreadyInUseException;
import com.spingboot.library_management_system.repository.MemberRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AuthService {
    private MemberRepository memberRepository;
    private PasswordEncoder passwordEncoder;

    public Member register(RegisterRequestDTO registerRequestDTO) {
        if(memberRepository.existsByEmail(registerRequestDTO.getEmail())){
            throw new EmailAlreadyInUseException("Email Already In Use");
        }
        String hashedPassword = passwordEncoder.encode(registerRequestDTO.getPassword());

        Member member = new Member();
        member.setEmail(registerRequestDTO.getEmail());
        member.setPassword(hashedPassword);
        member.setName(registerRequestDTO.getName());
        member.setRole(registerRequestDTO.getRole());

        return memberRepository.save(member);
    }
}
