package com.ironhack.jparelationships.repository;

import com.ironhack.jparelationships.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Event, Long> {
}
