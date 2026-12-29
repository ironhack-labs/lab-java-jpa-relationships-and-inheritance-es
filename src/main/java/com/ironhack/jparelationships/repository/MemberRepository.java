package com.ironhack.jparelationships.repository;

import com.ironhack.jparelationships.model.Member;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberRepository extends JpaRepository<Member, Long> {
}
