package com.example.photograph.controller;

import com.example.photograph.model.AppUser;
import com.example.photograph.model.Role;
import com.example.photograph.repository.RoleRepository;
import com.example.photograph.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService; // handles AppUser CRUD & signup
    private final PasswordEncoder passwordEncoder;// BCryptPasswordEncoder bean
    @Autowired
    private RoleRepository roleRepository;


    public AuthController(UserService userService, PasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
    }

    // Show signup form
    @GetMapping("/signup")
    public String signupForm(Model model) {
        model.addAttribute("user", new AppUser());
        return "signup"; // templates/signup.html
    }

    // Handle signup
    @PostMapping("/signup")
    public String signupSubmit(@ModelAttribute AppUser user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        Role userRole = roleRepository.findByName("ROLE_USER")
                .orElseThrow(() -> new RuntimeException("Default role not found"));

        user.setRole(userRole);

        userService.saveUser(user);
        return "redirect:/auth/login";
    }

    // Show login form
    @GetMapping("/login")
    public String loginForm() {
        return "login"; // templates/login.html
    }

    // Logout is handled automatically by Spring Security
}
