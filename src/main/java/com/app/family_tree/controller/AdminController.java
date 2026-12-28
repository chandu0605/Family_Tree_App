package com.app.family_tree.controller;

import com.app.family_tree.dto.FamilyAccessRequestDTO;
import com.app.family_tree.service.FamilyAccessService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final FamilyAccessService familyAccessService;

    public AdminController(FamilyAccessService familyAccessService){
        this.familyAccessService = familyAccessService;
    }

    @PostMapping("/share-family")
    public ResponseEntity<String> shareFamily(@RequestBody FamilyAccessRequestDTO request) {

        String response = familyAccessService.shareFamily(request);
        return ResponseEntity.ok(response);
    }
}
