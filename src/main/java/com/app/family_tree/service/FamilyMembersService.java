package com.app.family_tree.service;

import com.app.family_tree.model.FamilyMembers;
import com.app.family_tree.repository.FamilyMembersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FamilyMembersService {

    @Autowired
    private FamilyMembersRepository familyMembersRepository;

    // Adding Family Member
    public FamilyMembers saveMember(FamilyMembers member){
        return familyMembersRepository.save(member);
    }

    // Fetching all family membes details
    public List<FamilyMembers> getAllMembers(){
        return familyMembersRepository.findAll();
    }

    // Fetching Family Member details By Id
    public Optional<FamilyMembers> getMemberById(String id){
        return familyMembersRepository.findById(id);
    }

    // Fetch All family Members by using family Id
    public List<FamilyMembers> getMembersByFamilyId(Long familyId){
        return familyMembersRepository.findByFamilyId(familyId);
    }


    // Fetching children details by father id
    public List<FamilyMembers> getChildrenByFatherId(String fatherId){
        return familyMembersRepository.findByFatherId(fatherId);
    }

    // fetching Children details By mother Id
    public List<FamilyMembers> getChildrenByMotherId(String motherId){
        return familyMembersRepository.findByMotherId(motherId);
    }


    // Updating Family Members Details
    public FamilyMembers updatedMember(String id, FamilyMembers updatedMember){
        FamilyMembers existingMember = familyMembersRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("family member not found"));

        existingMember.setFirstName(updatedMember.getFirstName());
        existingMember.setLastName(updatedMember.getLastName());
        existingMember.setGender(updatedMember.getGender());
        existingMember.setDateOfBirth(updatedMember.getDateOfBirth());
        existingMember.setDateOfDeath(updatedMember.getDateOfDeath());
        existingMember.setOccupation(updatedMember.getOccupation());
        existingMember.setProfileImageUrl(updatedMember.getProfileImageUrl());

        return familyMembersRepository.save(existingMember);
    }


    //deleting Family member by Id
    public void deleteMember(String id){
        familyMembersRepository.deleteById(id);
    }
}
