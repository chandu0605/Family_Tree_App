package com.app.family_tree.dto;

import com.app.family_tree.model.FamilyPermission;

public class FamilyAccessRequestDTO {

    private String userEmail;
    private Long familyId;
    private FamilyPermission permission;

    public FamilyAccessRequestDTO() {

    }

    // Getter and Setters
    
    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public Long getFamilyId() {
        return familyId;
    }

    public void setFamilyId(Long familyId) {
        this.familyId = familyId;
    }

    public FamilyPermission getPermission() {
        return permission;
    }

    public void setPermission(FamilyPermission permission) {
        this.permission = permission;
    }
}
