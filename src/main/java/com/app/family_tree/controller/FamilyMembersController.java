package com.app.family_tree.controller;

import com.app.family_tree.dto.FamilyMembersRequestDTO;
import com.app.family_tree.dto.FamilyMembersResponseDTO;
import com.app.family_tree.model.FamilyDetails;
import com.app.family_tree.model.FamilyMembers;
import com.app.family_tree.repository.FamilyMembersRepository;
import com.app.family_tree.repository.FamilyRepository;
import com.app.family_tree.service.FamilyMembersService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/members/")
@Transactional
public class FamilyMembersController {

    @Autowired
    private FamilyMembersService familyMembersService;

    @Autowired
    private FamilyMembersRepository familyMembersRepository;

    @Autowired
    private FamilyRepository familyRepository;


    @PostMapping
    public ResponseEntity<FamilyMembersResponseDTO> addmember(@RequestBody FamilyMembersRequestDTO request){
        if(request.getId() == null || request.getId().isBlank()){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Member ID is required. Example: G1_001");
        }
        if (familyMembersRepository.existsById(request.getId())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Member ID already exista: "+ request.getId());
        }

        FamilyMembers member = new FamilyMembers();

        member.setId(request.getId());
        mapRequestToEntity(request,member);
        FamilyMembers savedMember = familyMembersService.saveMember(member);
        
        return ResponseEntity.status(HttpStatus.CREATED).body(mapEntityToResponse(savedMember));
    }

    private FamilyMembersResponseDTO mapEntityToResponse(
            FamilyMembers member) {

        FamilyMembersResponseDTO response =
                new FamilyMembersResponseDTO();

        response.setId(member.getId());
        response.setFirstName(member.getFirstName());
        response.setLastName(member.getLastName());
        response.setGender(member.getGender());
        response.setDateOfBirth(member.getDateOfBirth());
        response.setDateOfDeath(member.getDateOfDeath());
        response.setOccupation(member.getOccupation());
        response.setProfileImageUrl(member.getProfileImageUrl());


    private void mapRequestToEntity(
            FamilyMembersRequestDTO FamilyMembersRequestDTO request,
            FamilyMembers member) {

        member.setFirstName(request.getFirstName());
        member.setLastName(request.getLastName());
        member.setGender(request.getGender());
        member.setDateOfBirth(request.getDateOfBirth());
        member.setDateOfDeath(request.getDateOfDeath());
        member.setOccupation(request.getOccupation());
        member.setProfileImageUrl(request.getProfileImageUrl());

        // Set family
        FamilyDetails family = familyRepository.findById(request.getFamilyId())
                .orElseThrow(() -> new RuntimeException("Family not found"));

        member.setFamily(family);

        // Set father
        if (request.getFatherId() != null) {
            FamilyMembers father = familyMembersRepository.findById(request.getFatherId())
                    .orElseThrow(() -> new RuntimeException("Father not found"));

            member.setFather(father);
        } else {
            member.setFather(null);
        }

        // Set mother
        if (request.getMotherId() != null) {
            FamilyMembers mother = familyMembersRepository.findById(request.getMotherId())
                    .orElseThrow(() -> new RuntimeException("Mother not found"));

            member.setMother(mother);
        } else {
            member.setMother(null);
        }
    }

}
