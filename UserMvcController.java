package org.example.tpotest;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class UserMvcController {

    private final UserService service;

    public UserMvcController(UserService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("users", service.findAll());
        return "home";
    }

    @GetMapping("/user/{id}")
    public String details(@PathVariable Long id, Model model) {
        model.addAttribute("user",
                service.findById(id).orElseThrow());
        return "details";
    }

    @GetMapping("/register")
    public String form(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register")
    public String save(
            @Valid @ModelAttribute User user,
            BindingResult result) {

        if (result.hasErrors()) {
            return "register";
        }

        service.save(user);
        return "redirect:/";
    }
}