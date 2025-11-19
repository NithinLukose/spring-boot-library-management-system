package com.spingboot.library_management_system.service;

import com.spingboot.library_management_system.entity.Member;
import com.spingboot.library_management_system.repository.MemberRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Service
@AllArgsConstructor
public class LibraryUserDetailsService implements UserDetailsService {

    private MemberRepository memberRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        Member member = memberRepository.findByEmail(email).orElseThrow(()->new UsernameNotFoundException("User not found with email: " + email));
        return new User(member.getEmail(),member.getPassword(),getAuthorities(member.getRole()));

    }

    private Collection<? extends GrantedAuthority> getAuthorities(String role){

        return List.of(new SimpleGrantedAuthority(role));
    }
}
