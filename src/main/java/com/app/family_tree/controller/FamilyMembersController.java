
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
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/members")
@Transactional
public class FamilyMembersController {

    @Autowired
    private FamilyMembersService familyMembersService;

    @Autowired
    private FamilyMembersRepository familyMembersRepository;

    @Autowired
    private FamilyRepository familyRepository;


    // 1. ADD FAMILY MEMBER
    @PostMapping
    public ResponseEntity<FamilyMembersResponseDTO> addMember(
            @RequestBody FamilyMembersRequestDTO request) {

        if (request.getId() == null || request.getId().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Member ID is required. Example: G1_001");
        }   

        if (familyMembersRepository.existsById(request.getId())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Member ID already exists: " + request.getId());
        }

        FamilyMembers member = new FamilyMembers();

        member.setId(request.getId());

        mapRequestToEntity(request, member);

        FamilyMembers savedMember =
                familyMembersService.saveMember(member);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(mapEntityToResponse(savedMember));
    }


    // 2. GET ALL FAMILY MEMBERS
    @GetMapping
    public ResponseEntity<List<FamilyMembersResponseDTO>> getAllMembers() {

        List<FamilyMembersResponseDTO> response =
                familyMembersService.getAllMembers()
                        .stream()
                        .map(this::mapEntityToResponse)
                        .collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }


    // 3. GET FAMILY MEMBER BY ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getMemberById(
            @PathVariable String id) {

        FamilyMembers member =
                familyMembersService.getMemberById(id).orElse(null);

        if (member == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Family member not found.");
        }

        return ResponseEntity.ok(mapEntityToResponse(member));
    }


    // 4. GET MEMBERS BY FAMILY ID
    @GetMapping("/family/{familyId}")
    public ResponseEntity<List<FamilyMembersResponseDTO>>
    getMembersByFamilyId(@PathVariable Long familyId) {

        List<FamilyMembersResponseDTO> response =
                familyMembersService.getMembersByFamilyId(familyId)
                        .stream()
                        .map(this::mapEntityToResponse)
                        .collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }


    // 5. GET CHILDREN BY FATHER ID
    @GetMapping("/father/{fatherId}")
    public ResponseEntity<List<FamilyMembersResponseDTO>>
    getChildrenByFatherId(@PathVariable String fatherId) {

        List<FamilyMembersResponseDTO> response =
                familyMembersService.getChildrenByFatherId(fatherId)
                        .stream()
                        .map(this::mapEntityToResponse)
                        .collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }


    // 6. GET CHILDREN BY MOTHER ID
    @GetMapping("/mother/{motherId}")
    public ResponseEntity<List<FamilyMembersResponseDTO>>
    getChildrenByMotherId(@PathVariable String motherId) {

        List<FamilyMembersResponseDTO> response =
                familyMembersService.getChildrenByMotherId(motherId)
                        .stream()
                        .map(this::mapEntityToResponse)
                        .collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }


    // 7. UPDATE FAMILY MEMBER
    @PutMapping("/{id}")
    public ResponseEntity<?> updateMember(
            @PathVariable String id,
            @RequestBody FamilyMembersRequestDTO request) {

        FamilyMembers existingMember =
                familyMembersRepository.findById(id).orElse(null);

        if (existingMember == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Family member not found.");
        }

        // Member ID cannot be changed
        if (request.getId() != null &&
                !request.getId().equals(id)) {

            return ResponseEntity.badRequest()
                    .body("Member ID cannot be changed.");
        }

        mapRequestToEntity(request, existingMember);

        FamilyMembers updatedMember =
                familyMembersRepository.save(existingMember);

        return ResponseEntity.ok(mapEntityToResponse(updatedMember));
    }


    // 8. DELETE FAMILY MEMBER
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteMember(
            @PathVariable String id) {

        FamilyMembers member =
                familyMembersRepository.findById(id).orElse(null);

        if (member == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Family member not found.");
        }

        // Prevent deletion if this member has children
        boolean hasChildren =
                !familyMembersRepository.findByFatherId(id).isEmpty()
                        || !familyMembersRepository.findByMotherId(id).isEmpty();

        if (hasChildren) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("Cannot delete this member because children are linked to them.");
        }

        // Remove spouse relationships
        Set<FamilyMembers> spouses =
                Set.copyOf(member.getSpouses());

        for (FamilyMembers spouse : spouses) {
            member.removeSpouse(spouse);
        }

        familyMembersRepository.delete(member);

        return ResponseEntity.ok(
                "Family member deleted successfully.");
    }


    // 9. MAP REQUEST DTO TO ENTITY
    private void mapRequestToEntity(
            FamilyMembersRequestDTO request,
            FamilyMembers member) {

        member.setFirstName(request.getFirstName());
        member.setLastName(request.getLastName());
        member.setGender(request.getGender());
        member.setDateOfBirth(request.getDateOfBirth());
        member.setDateOfDeath(request.getDateOfDeath());
        member.setOccupation(request.getOccupation());
        member.setProfileImageUrl(request.getProfileImageUrl());


        // Set family
        FamilyDetails family = familyRepository
                .findById(request.getFamilyId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Family not found."));

        member.setFamily(family);


        // Set father
        if (request.getFatherId() != null) {

            FamilyMembers father = familyMembersRepository
                    .findById(request.getFatherId())
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND,
                            "Father not found."));

            member.setFather(father);

        } else {
            member.setFather(null);
        }


        // Set mother
        if (request.getMotherId() != null) {

            FamilyMembers mother = familyMembersRepository
                    .findById(request.getMotherId())
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND,
                            "Mother not found."));

            member.setMother(mother);

        } else {
            member.setMother(null);
        }


        // Set spouses
        if (request.getSpouseIds() != null) {

            Set<FamilyMembers> oldSpouses =
                    Set.copyOf(member.getSpouses());

            for (FamilyMembers spouse : oldSpouses) {
                member.removeSpouse(spouse);
            }

            for (String spouseId : request.getSpouseIds()) {

                if (spouseId.equals(member.getId())) {
                    throw new ResponseStatusException(
                            HttpStatus.BAD_REQUEST,
                            "A member cannot be their own spouse.");
                }

                FamilyMembers spouse = familyMembersRepository
                        .findById(spouseId)
                        .orElseThrow(() -> new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Spouse not found: " + spouseId));

                member.addSpouse(spouse);
            }
        }
    }


    // 10. MAP ENTITY TO RESPONSE DTO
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


        // Set family details
        response.setFamilyId(member.getFamily().getId());


        // Set father details
        if (member.getFather() != null) {

            response.setFatherId(member.getFather().getId());

            response.setFatherName(
                    member.getFather().getFirstName() + " " +
                            member.getFather().getLastName());
        }


        // Set mother details
        if (member.getMother() != null) {

            response.setMotherId(member.getMother().getId());

            response.setMotherName(
                    member.getMother().getFirstName() + " " +
                            member.getMother().getLastName());
        }


        // Set spouse details
        Set<String> spouseIds = member.getSpouses()
                .stream()
                .map(FamilyMembers::getId)
                .collect(Collectors.toSet());

        Set<String> spouseNames = member.getSpouses()
                .stream()
                .map(spouse ->
                        spouse.getFirstName() + " " +
                                spouse.getLastName())
                .collect(Collectors.toSet());

        response.setSpouseIds(spouseIds);
        response.setSpouseNames(spouseNames);

        return response;
    }

}
