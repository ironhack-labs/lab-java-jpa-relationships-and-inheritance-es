package com.ironhack.jparelationships.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Conference extends Event {

    // Inverse side. LAZY because a conference can have many speakers.
    @OneToMany(mappedBy = "conference", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Speaker> speakers = new ArrayList<>();

    protected Conference() {
        // required by JPA
    }

    public Conference(String title, LocalDate date, Integer duration, String location) {
        super(title, date, duration, location);
    }

    /** Keeps both sides of the relationship in sync. */
    public void addSpeaker(Speaker speaker) {
        speakers.add(speaker);
        speaker.setConference(this);
    }

    public List<Speaker> getSpeakers() {
        return speakers;
    }
}
