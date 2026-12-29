package com.ironhack.jparelationships.repository;

import com.ironhack.jparelationships.model.Guest;
import com.ironhack.jparelationships.model.GuestStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GuestRepository extends JpaRepository<Guest, Long> {

    List<Guest> findByStatus(GuestStatus status);
}
