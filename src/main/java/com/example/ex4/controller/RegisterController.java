package com.example.ex4.controller;

import com.example.ex4.model.dto.RegisterDto;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class RegisterController {

    @GetMapping("/register")
    public String showForm(Model model) {
        model.addAttribute("user", new RegisterDto());
        return "register-form";
    }

    @PostMapping("/register")
    public String register(
            @Valid @ModelAttribute("user") RegisterDto user,
            BindingResult result) {

        if (result.hasErrors()) {
            return "register-form";
        }

        return "success";
    }
}
