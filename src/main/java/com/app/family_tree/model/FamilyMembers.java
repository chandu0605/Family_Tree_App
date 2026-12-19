package com.app.family_tree.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "family_Members")
public class FamilyMembers {

    @Id
    @Column(length = 20, unique = true, nullable = false)
    private String id;

    // Personal Details
    private String firstName;

    private String lastName;

    private String gender;

    private LocalDate dateOfBirth;

    private LocalDate dateOfDeath;

    private String occupation;

    @Column(length = 500)
    private String profileImageUrl;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parentId",referencedColumnName="id",nullable = true)
    @JsonIgnore
    private FamilyMembers parent;

    // family RelationShip
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "family_id",nullable = false)
    @JsonIgnore
    private FamilyDetails family;


    private String spouseName;

    public FamilyMembers(){

    }


    //Getter and Setters


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public LocalDate getDateOfDeath() {
        return dateOfDeath;
    }

    public void setDateOfDeath(LocalDate dateOfDeath) {
        this.dateOfDeath = dateOfDeath;
    }

    public String getOccupation() {
        return occupation;
    }

    public void setOccupation(String occupation) {
        this.occupation = occupation;
    }

    public String getProfileImageUrl() {
        return profileImageUrl;
    }

    public void setProfileImageUrl(String profileImageUrl) {
        this.profileImageUrl = profileImageUrl;
    }

    public FamilyMembers getParent() {
        return parent;
    }

    public void setParent(FamilyMembers parent) {
        this.parent = parent;
    }

    public FamilyDetails getFamily() {
        return family;
    }

    public void setFamily(FamilyDetails family) {
        this.family = family;
    }

    public String getSpouseName() {
        return spouseName;
    }

    public void setSpouseName(String spouseName) {
        this.spouseName = spouseName;
    }
}

