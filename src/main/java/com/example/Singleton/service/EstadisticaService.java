package com.example.Singleton.service;

import org.springframework.stereotype.Service;

@Service
public class EstadisticaService {

    private int totalPeticiones ;

    public void incrimentarPeticiones () {
        totalPeticiones++;
    }

    public int obtenerTotalPeticiones () {
        return totalPeticiones ;
    }
    
}
