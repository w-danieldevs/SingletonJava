package com.example.Singleton.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Singleton.service.EstadisticaService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RequestMapping("/instructor")
@RestController
public class InstructorController {

    private final EstadisticaService estadisticaService;

    @GetMapping
    public String instructor () {
        estadisticaService.incrimentarPeticiones();
        return "instructor";
    }
    
}
