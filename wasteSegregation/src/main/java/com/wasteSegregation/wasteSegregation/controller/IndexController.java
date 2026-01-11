//package com.wasteSegregation.wasteSegregation.controller;
//
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//
//@Controller
//@RequestMapping("/wasteSegregation")
//public class IndexController {
//
//    // Serve the login page at the root of /wasteSegregation
//    @GetMapping
//    public String showLoginPage() {
//        return "login"; // Maps to the login.html template
//    }
//
//    // Process login form submissions
//    @PostMapping("/login")
//    public String processLogin(@RequestParam String username, @RequestParam String password, Model model) {
//        // Validate username and password
//        if ("admin".equals(username) && "admin".equals(password)) {
//            return "redirect:/wasteSegregation/dashboard"; // Redirect to dashboard on success
//        } else {
//            model.addAttribute("error", "Invalid username or password");
//            return "login"; // Reload login page with error message
//        }
//    }
//
//    // Serve the dashboard page after successful login
//    @GetMapping("/dashboard")
//    public String showDashboard() {
//        return "infoView"; // Maps to the infoView.html template
//    }
//}
