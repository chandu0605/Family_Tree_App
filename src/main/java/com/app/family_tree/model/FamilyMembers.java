package com.app.family_tree.model;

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
    @JoinColumn(name = "father_id")
    private FamilyMembers father;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "mother_id")
    private FamilyMembers mother;

    //Spuose RelationShip
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "family_member_spose",
            joinColumns = @JoinColumn(name = "member_id"),
            inverseJoinColumns = @JoinColumn(name = "spose_id"),
            uniqueConstraints = @UniqueConstraint(
                    columnNames = {"member_id", "spose_id"}
            )
    )
    private Set<FamilyMembers> spouses = new HashSet<>();

    // family RelationShip
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "family_id",nullable = false)
    private FamilyDetails family;


    // ADding Spuse
    public void addSpouse(FamilyMembers spouse){
        if(spouse == null || spouse == this){
            throw new IllegalArgumentException(
                    "Invalid Spouse RelationShip"
            );
        }
        this.spouses.add(spouse);
        spouse.getSpouses().add(this);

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

    public FamilyMembers getFather() {
        return father;
    }

    public void setFather(FamilyMembers father) {
        this.father = father;
    }

    public FamilyMembers getMother() {
        return mother;
    }

    public void setMother(FamilyMembers mother) {
        this.mother = mother;
    }

    public Set<FamilyMembers> getSpouses() {
        return spouses;
    }

    public void setSpouses(Set<FamilyMembers> spouses) {
        this.spouses = spouses;
    }

    public FamilyDetails getFamily() {
        return family;
    }

    public void setFamily(FamilyDetails family) {
        this.family = family;
    }

    public void removeSpouse(FamilyMembers spouse) {
        
    }
}

