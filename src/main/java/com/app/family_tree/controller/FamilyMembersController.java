package com.app.family_tree.controller;

import com.app.family_tree.dto.FamilyMembersRequestDTO;
import com.app.family_tree.dto.FamilyMembersResponseDTO;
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
    }

    private void mapRequestToEntity(FamilyMembersRequestDTO request, FamilyMembers member) {
        
    }

}
