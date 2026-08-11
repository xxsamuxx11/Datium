package com.sena.DATIUM.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class holaController {
    
    @GetMapping("/")
    public String inicio(){
        return "Hola gente desde Springboot :3";
    
    }

}
