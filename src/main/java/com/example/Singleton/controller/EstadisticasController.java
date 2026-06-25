package com.example.Singleton.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Singleton.service.EstadisticaService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RequestMapping ("/estadisticas")
@RestController
public class EstadisticasController {

    private final EstadisticaService estadisticaService;

    @GetMapping
    public int total(){
        return estadisticaService.obtenerTotalPeticiones();
        
    }
    
}
