package com.project.marketplace.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/api/salut")
    public String salut() {
        return "Scheletul aplicatiei functioneaza!";
    }
}