package com.app.family_tree.model;

import jakarta.persistence.*;

@Entity
@Table(
        name = "family_access",
        uniqueConstraints = {
                @UniqueConstraint(
                        columnNames = {"user_id","family_id"}
                )
        }
)
public class FamilyAccess {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // User receiving access
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id",nullable = false)
    private User user;

    // Family Being Shared
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "family_id", nullable = false)
    private FamilyDetails family;

    // Permission assigned to User
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private FamilyPermission permission;

    public FamilyAccess() {

    }

    // Getter and Setters


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public FamilyDetails getFamily() {
        return family;
    }

    public void setFamily(FamilyDetails family) {
        this.family = family;
    }

    public FamilyPermission getPermission() {
        return permission;
    }

    public void setPermission(FamilyPermission permission) {
        this.permission = permission;
    }
}
