package com.ironhack.jparelationships.repository;

import com.ironhack.jparelationships.model.Contact;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContactRepository extends JpaRepository<Contact, Long> {
}
