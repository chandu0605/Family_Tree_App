package com.app.family_tree.controller;

import com.app.family_tree.model.FamilyDetails;
import com.app.family_tree.service.FamilyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/families/")
public class FamilyController {

    @Autowired
    private FamilyService familyService;    


    // Adding  a family
    @PostMapping
    public FamilyDetails saveFamily(@RequestBody FamilyDetails family){
        return familyService.saveFamily(family);
    }


    //Getting all family details
    @GetMapping
    public List<FamilyDetails> getAllFamalies(){
        return familyService.getAllFamalies();
    }

    // Fetching a single family details By Id
    @GetMapping("/{id}")
    public FamilyDetails getFamilyById(@PathVariable Long id){
        return familyService.getFamilyById(id);
    }

    //Updating family Details By Id
    @PutMapping("/{id}")
    public FamilyDetails updateFamily(@PathVariable Long id, @RequestBody FamilyDetails family){
        FamilyDetails existingFamily = familyService.getFamilyById(id);

        if(existingFamily == null){
            return null;
        }

        existingFamily.setFamilyName(family.getFamilyName());
        existingFamily.setDescription(family.getDescription());
        existingFamily.setCreatedAt(family.getCreatedAt()); 

        return familyService.saveFamily(existingFamily);
    }


    // Deleting family By Id
    @DeleteMapping("/{id}")
    public String deleteFamily(@PathVariable Long id){
        familyService.deleteFamily(id);
        return "Family Details Deleted Successfully..!";
    }
}
