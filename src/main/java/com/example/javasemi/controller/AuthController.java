package com.example.javasemi.controller;

import com.example.javasemi.models.Message;
import com.example.javasemi.models.User;
import com.example.javasemi.repository.MessageRepository;
import com.example.javasemi.repository.UserRepository;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;
import java.sql.Timestamp;
import java.util.List;

@Controller
public class AuthController {

    private final UserRepository userRepo;
    private final MessageRepository messageRepo;
    private final BCryptPasswordEncoder encoder;

    public AuthController(UserRepository userRepo, MessageRepository messageRepo, BCryptPasswordEncoder encoder) {
        this.userRepo = userRepo;
        this.messageRepo = messageRepo;
        this.encoder = encoder;
    }

    @GetMapping("/")
    public String index(Model model, Principal principal) {
        if (principal != null) {
            String email = principal.getName();
            User user = userRepo.findByEmail(email);
            if (user != null) {
                model.addAttribute("userName", user.getName());
                model.addAttribute("isAdmin", user.getAdmin());
                System.out.println("DEBUG: User " + user.getEmail() + " isAdmin: " + user.getAdmin());
            }
        }
        return "index";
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

        if (userRepo.findByEmail(email) != null) {
            redirectAttributes.addFlashAttribute("error", "Email already registered!");
            return "redirect:/register";
        }

        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(encoder.encode(password));
        user.setAdmin(false);

        userRepo.save(user);

        redirectAttributes.addFlashAttribute("success", "Registration successful! Please login.");
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/contact")
    public String contactForm() {
        return "contact";
    }

    @PostMapping("/contact")
    public String handleContactForm(@RequestParam("message") String messageContent,
                                    Principal principal,
                                    RedirectAttributes redirectAttributes) {
        Message message = new Message();
        message.setMessage(messageContent);
        message.setSentAt(new Timestamp(System.currentTimeMillis()));

        if (principal != null) {
            String email = principal.getName();
            User user = userRepo.findByEmail(email);
            if (user != null) {
                message.setName(user.getName());
                message.setEmail(user.getEmail());
                message.setRole(user.getAdmin() ? "admin" : "normal user");
            }
        } else {
            message.setName("none");
            message.setEmail("none");
            message.setRole("visitor");
        }

        if (messageContent.trim().isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Message cannot be empty.");
            return "redirect:/contact";
        }

        messageRepo.save(message);
        redirectAttributes.addFlashAttribute("success", "Message sent successfully!");
        return "redirect:/contact";
    }

    @GetMapping("/messages")
    public String showMessages(Model model, Principal principal) {
        if (principal == null) {
            return "redirect:/login";
        }
        List<Message> messages = messageRepo.findAll(Sort.by(Sort.Direction.DESC, "sentAt"));
        model.addAttribute("messages", messages);
        String email = principal.getName();
        User user = userRepo.findByEmail(email);
        if (user != null) {
            model.addAttribute("userName", user.getName());
        }
        return "messages";
    }
}
