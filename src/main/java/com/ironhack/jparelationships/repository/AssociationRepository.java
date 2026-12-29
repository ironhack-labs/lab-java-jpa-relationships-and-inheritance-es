package com.ironhack.jparelationships.repository;

import com.ironhack.jparelationships.model.Association;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AssociationRepository extends JpaRepository<Association, Long> {
}
