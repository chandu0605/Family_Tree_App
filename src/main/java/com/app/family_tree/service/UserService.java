package com.app.family_tree.service;

import com.app.family_tree.dto.LoginResponseDTO;
import com.app.family_tree.dto.UserLoginDTO;
import com.app.family_tree.dto.UserRegisterDTO;
import com.app.family_tree.model.User;
import com.app.family_tree.model.UserRole;
import com.app.family_tree.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JWTService jwtService;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder,JWTService jwtService){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    // User Registration
    public User registerUser(UserRegisterDTO request) {

        if(userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already registered");
        }

        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());

        user.setPassword(
            passwordEncoder.encode(request.getPassword())
        );

        user.setRole(UserRole.USER);
        user.setEnabled(true);

        return userRepository.save(user);
    }

    //User Login

    public LoginResponseDTO loginUser(UserLoginDTO request){

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(()->new RuntimeException("Invalid email or password"));

        if(!user.isEnabled()) {
            throw new RuntimeException("User account is disabled");
        }

        if(!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword())) {
            throw new RuntimeException("Invalid email or password");
        }

        String token = jwtService.generateToken(user);

        return new LoginResponseDTO(
                "Login Successful",
                token,
                user.getName(),
                user.getEmail(),
                user.getRole().name()
        );
    }
}
