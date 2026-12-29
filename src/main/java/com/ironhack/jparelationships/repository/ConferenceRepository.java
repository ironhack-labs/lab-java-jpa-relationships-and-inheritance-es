package com.ironhack.jparelationships.repository;

import com.ironhack.jparelationships.model.Conference;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConferenceRepository extends JpaRepository<Conference, Long> {
}
