package com.ironhack.jparelationships.repository;

import com.ironhack.jparelationships.model.Speaker;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpeakerRepository extends JpaRepository<Speaker, Long> {
}
