package com.app.family_tree.dto;

import java.time.LocalDate;
import java.util.Set;

public class FamilyMembersRequestDTO {

    private String id;

    private String firstName;
    private String lastName;
    private String gender;

    private LocalDate dateOfBirth;
    private LocalDate dateOfDeath;

    private String occupation;
    private String profileImageUrl;

    private Long familyId;
    private String fatherId;
    private String motherId;

    private Set<String> spouseIds;

    public void setId(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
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

    public Long getFamilyId() {
        return familyId;
    }

    public void setFamilyId(Long familyId) {
        this.familyId = familyId;
    }

    public String getFatherId() {
        return fatherId;
    }

    public void setFatherId(String fatherId) {
        this.fatherId = fatherId;
    }

    public String getMotherId() {
        return motherId;
    }

    public void setMotherID(String motherId) {
        this.motherId = motherId;
    }

    public Set<String> getSpouseIds() {
        return spouseIds;
    }

    public void setSpouseIds(Set<String> spouseIds) {
        this.spouseIds = spouseIds;
    }


}
