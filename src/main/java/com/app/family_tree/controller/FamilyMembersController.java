package com.app.family_tree.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import com.app.family_tree.dto.FamilyMembersRequestDTO;
import com.app.family_tree.dto.FamilyMembersResponseDTO;
import com.app.family_tree.model.FamilyDetails;
import com.app.family_tree.model.FamilyMembers;
import com.app.family_tree.repository.FamilyMembersRepository;
import com.app.family_tree.repository.FamilyRepository;

@RestController
@RequestMapping("/api/members")
public class FamilyMembersController {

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
                    HttpStatus.BAD_REQUEST, "Member ID is required");
        }

        if (familyMembersRepository.existsById(request.getId())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Member ID already exists");
        }

        FamilyMembers member = new FamilyMembers();

        mapRequestToEntity(request, member);

        member.setId(request.getId());

        FamilyMembers savedMember =
                familyMembersRepository.save(member);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(mapEntityToResponse(savedMember));
    }

    // 2. GET ALL MEMBERS
    @GetMapping
    public ResponseEntity<List<FamilyMembersResponseDTO>> getAllMembers() {

        List<FamilyMembersResponseDTO> response =
                familyMembersRepository.findAll()
                        .stream()
                        .map(this::mapEntityToResponse)
                        .collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }

    // 3. GET MEMBER BY ID
    @GetMapping("/{id}")
    public ResponseEntity<FamilyMembersResponseDTO> getMemberById(
            @PathVariable String id) {

        FamilyMembers member = familyMembersRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Member not found"));

        return ResponseEntity.ok(mapEntityToResponse(member));
    }

    // 4. GET MEMBERS BY FAMILY ID
    @GetMapping("/family/{familyId}")
    public ResponseEntity<List<FamilyMembersResponseDTO>> getMembersByFamilyId(
            @PathVariable Long familyId) {

        List<FamilyMembersResponseDTO> response =
                familyMembersRepository.findByFamilyId(familyId)
                        .stream()
                        .map(this::mapEntityToResponse)
                        .collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }

    // 5. GET CHILDREN BY PARENT ID
    @GetMapping("/parent/{parentId}/children")
    public ResponseEntity<List<FamilyMembersResponseDTO>> getChildren(
            @PathVariable String parentId) {

        if (!familyMembersRepository.existsById(parentId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Parent not found");
        }

        List<FamilyMembersResponseDTO> response =
                familyMembersRepository.findByParentId(parentId)
                        .stream()
                        .map(this::mapEntityToResponse)
                        .collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }

    // 6. UPDATE MEMBER
    @PutMapping("/{id}")
    public ResponseEntity<FamilyMembersResponseDTO> updateMember(
            @PathVariable String id,
            @RequestBody FamilyMembersRequestDTO request) {

        FamilyMembers member = familyMembersRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Member not found"));

        if (request.getId() != null && !request.getId().equals(id)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Member ID cannot be changed");
        }

        mapRequestToEntity(request, member);

        FamilyMembers updatedMember =
                familyMembersRepository.save(member);

        return ResponseEntity.ok(mapEntityToResponse(updatedMember));
    }

    // 7. DELETE MEMBER
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteMember(
            @PathVariable String id) {

        FamilyMembers member = familyMembersRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Member not found"));

        boolean hasChildren =
                !familyMembersRepository.findByParentId(id).isEmpty();

        if (hasChildren) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Cannot delete member because children are linked to this member");
        }

        familyMembersRepository.delete(member);

        return ResponseEntity.ok("Member deleted successfully");
    }

    // 8. MAP REQUEST DTO TO ENTITY
    private void mapRequestToEntity(
            FamilyMembersRequestDTO request,
            FamilyMembers member) {

        member.setFirstName(request.getFirstName());
        member.setLastName(request.getLastName());
        member.setProfileImageUrl(request.getProfileImageUrl());
        member.setDateOfBirth(request.getDateOfBirth());
        member.setDateOfDeath(request.getDateOfDeath());
        member.setSpouseName(request.getSpouseName());
        member.setGender(request.getGender());
        member.setOccupation(request.getOccupation());

        // FAMILY ID (OPTIONAL)
        if (request.getFamilyId() != null) {

            FamilyDetails family = familyRepository
                    .findById(request.getFamilyId())
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND, "Family not found"));

            member.setFamily(family);

        } else {
            member.setFamily(null);
        }

        // PARENT ID (OPTIONAL)
        if (request.getParentId() != null
                && !request.getParentId().isBlank()) {

            if (request.getParentId().equals(member.getId())) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "A member cannot be their own parent");
            }

            FamilyMembers parent = familyMembersRepository
                    .findById(request.getParentId())
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND, "Parent not found"));

            member.setParent(parent);

        } else {
            member.setParent(null);
        }
    }

    // 9. MAP ENTITY TO RESPONSE DTO
    private FamilyMembersResponseDTO mapEntityToResponse(
            FamilyMembers member) {

        FamilyMembersResponseDTO response =
                new FamilyMembersResponseDTO();

        response.setId(member.getId());
        response.setFirstName(member.getFirstName());
        response.setLastName(member.getLastName());
        response.setProfileImageUrl(member.getProfileImageUrl());

        // FAMILY ID
        if (member.getFamily() != null) {
            response.setFamilyId(member.getFamily().getId());
        }

        // PARENT ID
        if (member.getParent() != null) {
            response.setParentId(member.getParent().getId());
        }

        // CHILDREN NAMES
        List<String> childrenNames =
                familyMembersRepository.findByParentId(member.getId())
                        .stream()
                        .map(child -> child.getFirstName() + " "
                                + child.getLastName())
                        .collect(Collectors.toList());

        response.setChildrenNames(childrenNames);

        response.setDateOfBirth(member.getDateOfBirth());
        response.setDateOfDeath(member.getDateOfDeath());
        response.setSpouseName(member.getSpouseName());
        response.setGender(member.getGender());
        response.setOccupation(member.getOccupation());

        return response;
    }
}