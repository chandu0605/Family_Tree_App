package com.app.family_tree.service;

import com.app.family_tree.model.FamilyDetails;
import com.app.family_tree.repository.FamilyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FamilyService {

    @Autowired
    private FamilyRepository familyRepository;

    //Creating New Family
    public FamilyDetails saveFamily(FamilyDetails family){
        return familyRepository.save(family);
    }

    //Getting all families details
    public List<FamilyDetails> getAllFamalies(){
        return familyRepository.findAll();
    }

    // Find a family details by Id
    public FamilyDetails getFamilyById(Long id){
        return familyRepository.findById(id).orElse(null);
    }


    // Updating Family Details
    public FamilyDetails updatedFamily(Long id, FamilyDetails updatedFamily){
        FamilyDetails existingFamily = familyRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("family not found"));

        existingFamily.setFamilyName(updatedFamily.getFamilyName());
        existingFamily.setDescription(updatedFamily.getDescription());
        existingFamily.setCreatedAt(updatedFamily.getCreatedAt());

        return familyRepository.save(existingFamily);
    }
    // Deleting family By Id
    public void deleteFamily(Long id){
        familyRepository.deleteById(id);
    }
}
