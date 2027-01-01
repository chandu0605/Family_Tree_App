package com.app.family_tree.service;

import com.app.family_tree.dto.FamilyAccessRequestDTO;
import com.app.family_tree.model.FamilyAccess;
import com.app.family_tree.model.FamilyDetails;
import com.app.family_tree.model.User;
import com.app.family_tree.repository.FamilyAccessRepository;
import com.app.family_tree.repository.FamilyRepository;
import com.app.family_tree.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FamilyAccessService {

    private final FamilyAccessRepository familyAccessRepository;
    private final UserRepository userRepository;
    private final FamilyRepository familyRepository;

    public FamilyAccessService(
            FamilyAccessRepository familyAccessRepository,
            UserRepository userRepository,
            FamilyRepository familyRepository){

        this.familyAccessRepository = familyAccessRepository;
        this.userRepository = userRepository;
        this.familyRepository = familyRepository;
    }

    public String shareFamily(FamilyAccessRequestDTO request) {

        // Verify Admin authority
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        boolean isAdmin = authentication.getAuthorities()
                .stream()
                .anyMatch(authority -> authority.getAuthority().equals("ROLE_ADMIN"));

        if (!isAdmin) {
            throw new RuntimeException("Only Admin can share family access");
        }

        // Find User By Email
        User user = userRepository.findByEmail(
                    request.getUserEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Find family by ID
        FamilyDetails family = familyRepository.findById(
                        request.getFamilyId())
                .orElseThrow(() -> new RuntimeException("Family not found"));

        // Check duplicate access
        if (familyAccessRepository
                .existsByUserIdAndFamilyId(
                        user.getId(), family.getId()))  {
            throw new RuntimeException("This user already has access to this family");
        }

        // Create family access

        FamilyAccess familyAccess = new FamilyAccess();

        familyAccess.setUser(user);
        familyAccess.setFamily(family);
        familyAccess.setPermission(request.getPermission());

        familyAccessRepository.save(familyAccess);

        return "Family shared successFully with "
                +user.getEmail()
                + " as "
                + request.getPermission();
    }

    //Getting all family Members Permission
    public List<FamilyAccess> getFamilyAccess(Long familyId) {

        // Check Admin authority

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        boolean isAdmin = authentication.getAuthorities()
                .stream()
                .anyMatch(authority ->authority.getAuthority().equals("ROLE_ADMIN"));

        if(!isAdmin) {
            throw new RuntimeException("Only Admin can view family access details");
        }

        //Check Whether family exists
        FamilyDetails family = familyRepository.findById(familyId).orElseThrow(()-> new RuntimeException("Family not Found"));

        // Get all Users who have access to this family
        return familyAccessRepository.findByFamilyId(family.getId());

    }

    // Updating the family Members permission
    public String updateFamilyPermission(FamilyAccessRequestDTO request) {

        //verify the admin authority
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        System.out.println("Logged-in user: " + authentication.getName());

        System.out.println("User authorities: "  + authentication.getAuthorities());


        boolean isAdmin = authentication.getAuthorities()
                .stream()
                .anyMatch(authority ->
                        authority.getAuthority().equals("ROLE_ADMIN"));

        if(!isAdmin) {
            throw new RuntimeException("ONLY Admin can update family permission");
        }

        // Find User by email

        User user = userRepository.findByEmail(
                    request.getUserEmail())
                    .orElseThrow(()->new RuntimeException("Family not Found"));

        // Find By Family Id
        FamilyDetails family = familyRepository.findById(
                request.getFamilyId())
                .orElseThrow(()->new RuntimeException("Family Not found"));


        // Find existing family Access

        FamilyAccess familyAccess = familyAccessRepository.findByUserIdAndFamilyId(
                                        user.getId(), family.getId())
                .orElseThrow(()->new RuntimeException("this user does not have access to this family"));


        //Update Family permission

        familyAccess.setPermission(request.getPermission());
        familyAccessRepository.save(familyAccess);

        return "Family permission update Successfully to "+request.getPermission();
    }

    // Deleting the family members access

    public String removeFamilyAccess(Long userId, Long familyId) {

        // 1. verify admin Authority
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        boolean isAdmin = authentication.getAuthorities()
                .stream()
                .anyMatch(authority -> "ROLE_ADMIN".equals(authority.getAuthority()));

        if(!isAdmin) {
            throw new RuntimeException("Only Admin can remove family Access");
        }

        //2. Check whether user exists
        User user = userRepository.findById(userId).orElseThrow(()->new RuntimeException("User not found"));

        //3 Check wether family exists
        FamilyDetails family = familyRepository.findById(familyId).orElseThrow(()-> new RuntimeException("family Not found"));

        // 4 Check whether access exist
        FamilyAccess familyAccess = familyAccessRepository.findByUserIdAndFamilyId(user.getId(), family.getId())
                .orElseThrow(()->new RuntimeException("User does not have access to this family"));

        // 5 Remove family access
        familyAccessRepository.delete(familyAccess);

        return "Family access removed successfully for "+user.getEmail();
    }

}
