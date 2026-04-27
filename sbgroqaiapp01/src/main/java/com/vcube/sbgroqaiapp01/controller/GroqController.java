package com.vcube.sbgroqaiapp01.controller;

import com.vcube.sbgroqaiapp01.service.GroqService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class GroqController {

    @Autowired
    private GroqService service;

    @GetMapping("/chat")
    public String chat(@RequestParam String message) {
        System.out.println("Controller Hit: " + message);
        return service.callGroq(message);
    }
}