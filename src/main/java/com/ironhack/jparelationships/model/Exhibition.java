package com.ironhack.jparelationships.model;

import jakarta.persistence.Entity;

import java.time.LocalDate;

/** An exhibition has no fields beyond those of Event. */
@Entity
public class Exhibition extends Event {

    protected Exhibition() {
        // required by JPA
    }

    public Exhibition(String title, LocalDate date, Integer duration, String location) {
        super(title, date, duration, location);
    }
}
