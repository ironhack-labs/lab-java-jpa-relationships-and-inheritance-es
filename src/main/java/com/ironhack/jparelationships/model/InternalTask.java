package com.ironhack.jparelationships.model;

import jakarta.persistence.Entity;

import java.time.LocalDate;

/** An internal task has no fields beyond those of Task. */
@Entity
public class InternalTask extends Task {

    protected InternalTask() {
        // required by JPA
    }

    public InternalTask(String title, LocalDate dueDate, boolean completed) {
        super(title, dueDate, completed);
    }
}
