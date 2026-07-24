package com.ncs.main.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {
        log.info("Home API invoked.");
        return "Welcome to Spring Boot LDAP Authentication";
    }

    @GetMapping("/user")
    public String user() {
        log.info("User API invoked.");
        return "Welcome User. LDAP Authentication Successful.";
    }

    @GetMapping("/admin")
    public String admin() {
        log.info("Admin API invoked.");
        return "Welcome Admin. LDAP Authentication Successful.";
    }

    @GetMapping("/health")
    public String health() {
        log.info("Health API invoked.");
        return "Application is running successfully.";
    }
}