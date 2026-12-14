package com.app.family_tree.repository;

import com.app.family_tree.model.FamilyMembers;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FamilyMembersRepository extends JpaRepository<FamilyMembers, String> {

    // Finding family By Id
    List<FamilyMembers> findByFamilyId(Long familyId);

    //Finding Father By Id
    List<FamilyMembers> findByFatherId(String fatherId);

    //Finding Mother BY Id
    List<FamilyMembers> findByMotherId(String MotherId);


}
