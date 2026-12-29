package com.ironhack.jparelationships.repository;

import com.ironhack.jparelationships.model.Exhibition;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExhibitionRepository extends JpaRepository<Exhibition, Long> {
}
