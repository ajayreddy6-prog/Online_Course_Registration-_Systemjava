package com.example.courseregistration.controller;

import com.example.courseregistration.model.Student;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ViewController {

    @GetMapping({"/", "/login"})
    public String login(HttpSession session) {
        Student user = (Student) session.getAttribute("currentUser");
        if (user != null) {
            if ("ADMIN".equals(user.getRole())) {
                return "redirect:/admin";
            }
            return "redirect:/catalog";
        }
        return "login";
    }

    @GetMapping("/catalog")
    public String catalog(HttpSession session) {
        Student user = (Student) session.getAttribute("currentUser");
        if (user == null) {
            return "redirect:/login";
        }
        if ("ADMIN".equals(user.getRole())) {
            return "redirect:/admin";
        }
        return "catalog";
    }

    @GetMapping("/enrolled")
    public String enrolled(HttpSession session) {
        Student user = (Student) session.getAttribute("currentUser");
        if (user == null) {
            return "redirect:/login";
        }
        if ("ADMIN".equals(user.getRole())) {
            return "redirect:/admin";
        }
        return "enrolled";
    }

    @GetMapping("/profile")
    public String profile(HttpSession session) {
        Student user = (Student) session.getAttribute("currentUser");
        if (user == null) {
            return "redirect:/login";
        }
        if ("ADMIN".equals(user.getRole())) {
            return "redirect:/admin";
        }
        return "profile";
    }

    @GetMapping("/admin")
    public String admin(HttpSession session) {
        Student user = (Student) session.getAttribute("currentUser");
        if (user == null) {
            return "redirect:/login";
        }
        if (!"ADMIN".equals(user.getRole())) {
            return "redirect:/catalog";
        }
        return "admin";
    }
}
