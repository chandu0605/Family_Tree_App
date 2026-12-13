package com.app.family_tree.repository;

import com.app.family_tree.model.FamilyDetails;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FamilyRepository extends JpaRepository<FamilyDetails,Long> {
}
