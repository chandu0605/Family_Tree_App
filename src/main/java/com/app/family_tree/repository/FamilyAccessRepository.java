package com.app.family_tree.repository;

import com.app.family_tree.model.FamilyAccess;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FamilyAccessRepository extends JpaRepository<FamilyAccess, Long> {

    // Find all families shared with a particular user
    List<FamilyAccess> findByUserId(Long userId);

    // Find all users who have access to a particular family
    List<FamilyAccess> findByFamilyId(Long familyId);

    // Check wheather a user already has access to a family
    boolean existsByUserIdAndFamilyId(Long userId, Long familyId);

    // Find a particular user's permission for a family
    Optional<FamilyAccess> findByUserIdAndFamilyId(Long userId, Long familyId);

    // Remove a user's access to a particular family
    void deleteByUserIdAndFamilyId(Long userId, Long familyId);


}
