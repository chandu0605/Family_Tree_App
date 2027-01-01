package com.app.family_tree.controller;

import com.app.family_tree.dto.FamilyAccessRequestDTO;
import com.app.family_tree.model.FamilyAccess;
import com.app.family_tree.service.FamilyAccessService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final FamilyAccessService familyAccessService;

    public AdminController(FamilyAccessService familyAccessService){
        this.familyAccessService = familyAccessService;
    }

    //Giving the access to the user
    @PostMapping("/share-family")
    public ResponseEntity<String> shareFamily(@RequestBody FamilyAccessRequestDTO request) {

        String response = familyAccessService.shareFamily(request);
        return ResponseEntity.ok(response);
    }


    // get all users who have access to a particular family
    @GetMapping("/family/{familyId}/permissions")
    public ResponseEntity<List<FamilyAccess>> getFamilyAccess(@PathVariable Long familyId) {

        List<FamilyAccess> response = familyAccessService.getFamilyAccess(familyId);

        return ResponseEntity.ok(response);
    }

    //Updating the family access
    @PutMapping("/update-family-permission")
    public ResponseEntity<String> updateFamilyPermission(@RequestBody FamilyAccessRequestDTO request) {

        System.out.println("PUT UPDATE PERMISSION CONTROLLER ENTERED");
        String response = familyAccessService.updateFamilyPermission(request);

        return ResponseEntity.ok(response);
    }
    
    // Deleting the family members acccess
    @DeleteMapping("/remove-family-access")
    public ResponseEntity<String> removeFamilyAccess(@RequestParam Long userId, @RequestParam Long familyId) {

        String response = familyAccessService.removeFamilyAccess(userId, familyId);

        return ResponseEntity.ok(response);
    }
}
