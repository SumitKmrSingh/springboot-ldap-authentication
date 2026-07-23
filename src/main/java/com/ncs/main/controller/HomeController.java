package com.ncs.main.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {
        log.info("Home API Invoked");
        return "Welcome to Spring Boot LDAP";
    }

    @GetMapping("/user")
    public String user() {
        log.info("User API Invoked");
        return "Welcome User";
    }

    @GetMapping("/admin")
    public String admin() {
        log.info("Admin API Invoked");
        return "Welcome Admin";
    }
}