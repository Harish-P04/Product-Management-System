package com.example.pms.controller;

import com.example.pms.model.User;
import com.example.pms.service.AuthService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService service;

    @PostMapping("/login")
    public String login(@RequestBody User u, HttpSession session){
        User user = service.login(u.getUsername(), u.getPassword());

        if(user != null){
            session.setAttribute("user", user);
            return "success";
        }
        return "fail";
    }

    @PostMapping("/logout")
    public void logout(HttpSession session){
        session.invalidate();
    }
}