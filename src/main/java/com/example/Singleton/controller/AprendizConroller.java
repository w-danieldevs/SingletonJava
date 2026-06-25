package com.example.Singleton.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Singleton.service.EstadisticaService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("/aprendiz")
public class AprendizConroller {

    private final EstadisticaService estadisticaService;

    @GetMapping
    public String listar (){
        estadisticaService.incrimentarPeticiones();

        return "Aprendiz";
    }
    
}
