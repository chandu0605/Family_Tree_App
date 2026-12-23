package com.app.family_tree.controller;

import com.app.family_tree.dto.LoginResponseDTO;
import com.app.family_tree.dto.UserLoginDTO;
import com.app.family_tree.dto.UserRegisterDTO;
import com.app.family_tree.model.User;
import com.app.family_tree.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }


    // User Registration end point
    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody UserRegisterDTO request){

        //System.out.println("Registration API called...");
        User user = userService.registerUser(request);
        //System.out.println("User registered with ID: "+ user.getId());
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("User Registered Successfully.User ID: "+ user.getId());
    }


    // User Login
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> loginUser(@RequestBody UserLoginDTO request){

        LoginResponseDTO response = userService.loginUser(request);

        return ResponseEntity.ok(response);
    }
}
