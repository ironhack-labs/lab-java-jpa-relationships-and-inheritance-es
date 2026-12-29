package com.ironhack.jparelationships.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Division {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String district;

    // A division has one president, who is one of its members. Many divisions to one association.
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "president_id")
    private Member president;

    // Owning side: the foreign key association_id lives in the division table.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "association_id")
    private Association association;

    // Inverse side. LAZY because a division can have many members.
    @OneToMany(mappedBy = "division", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Member> members = new ArrayList<>();

    protected Division() {
        // required by JPA
    }

    public Division(String name, String district) {
        this.name = name;
        this.district = district;
    }

    /** Keeps both sides of the relationship in sync. */
    public void addMember(Member member) {
        members.add(member);
        member.setDivision(this);
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public Member getPresident() {
        return president;
    }

    public void setPresident(Member president) {
        this.president = president;
    }

    public Association getAssociation() {
        return association;
    }

    public void setAssociation(Association association) {
        this.association = association;
    }

    public List<Member> getMembers() {
        return members;
    }

    @Override
    public String toString() {
        return "Division{id=" + id + ", name='" + name + "', district='" + district + "'}";
    }
}
