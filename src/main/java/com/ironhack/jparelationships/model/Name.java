package com.ironhack.jparelationships.model;

import jakarta.persistence.Embeddable;

/** Value object stored in the columns of the owning entity (no table of its own). */
@Embeddable
public class Name {

    private String salutation;
    private String firstName;
    private String middleName;
    private String lastName;

    protected Name() {
        // required by JPA
    }

    public Name(String salutation, String firstName, String middleName, String lastName) {
        this.salutation = salutation;
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
    }

    public String getSalutation() {
        return salutation;
    }

    public void setSalutation(String salutation) {
        this.salutation = salutation;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    @Override
    public String toString() {
        return salutation + " " + firstName + " " + middleName + " " + lastName;
    }
}
