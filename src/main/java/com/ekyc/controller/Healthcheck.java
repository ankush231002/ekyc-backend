package com.ekyc.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Healthcheck {
    @GetMapping("/h")
    public String health(){
        String cool = "cool, everything is right";
        return cool;
    }
}
