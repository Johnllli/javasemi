package com.example.javasemi.controller;

import com.example.javasemi.models.User;
import com.example.javasemi.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal; // Import Principal

@Controller
public class AuthController {

    private final UserRepository repo;
    private final BCryptPasswordEncoder encoder;

    public AuthController(UserRepository repo, BCryptPasswordEncoder encoder) {
        this.repo = repo;
        this.encoder = encoder;
    }

    @GetMapping("/") // New method to handle the root path
    public String index(Model model, Principal principal) {
        if (principal != null) {
            // User is logged in
            String email = principal.getName(); // Get the email (username) of the logged-in user
            User user = repo.findByEmail(email);
            if (user != null) {
                model.addAttribute("userName", user.getName()); // Add user's name to the model
                model.addAttribute("isAdmin", user.getAdmin()); // Add isAdmin flag to the model
                // --- TEMPORARY LOGGING FOR DEBUGGING ---
                System.out.println("DEBUG: User " + user.getEmail() + " isAdmin: " + user.getAdmin());
                // ---------------------------------------
            }
        }
        return "index"; // Return the index.html template
    }

    @GetMapping("/register")
    public String registerForm(Model model) {
        return "register";
    }

    @PostMapping("/register")
    public String register(@RequestParam("name") String name,
                           @RequestParam("email") String email,
                           @RequestParam("password") String password,
                           @RequestParam("confirmPassword") String confirmPassword,
                           RedirectAttributes redirectAttributes) {

        if (!password.equals(confirmPassword)) {
            redirectAttributes.addFlashAttribute("error", "Passwords do not match!");
            return "redirect:/register";
        }

        if (repo.findByEmail(email) != null) {
            redirectAttributes.addFlashAttribute("error", "Email already registered!");
            return "redirect:/register";
        }

        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(encoder.encode(password));
        user.setAdmin(false);

        repo.save(user);

        redirectAttributes.addFlashAttribute("success", "Registration successful! Please login.");
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }
}
