package com.spingboot.library_management_system.repository;

import com.spingboot.library_management_system.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MemberRepository extends JpaRepository<Member, Long> {
    public boolean existsByEmail(String email);
    public Optional<Member> findByEmail(String email);
}
