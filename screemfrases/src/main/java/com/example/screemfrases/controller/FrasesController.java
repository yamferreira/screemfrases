package com.example.screemfrases.controller;

import com.example.screemfrases.dto.FrasesDTO;
import com.example.screemfrases.service.FraseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.RestController;

@RestController
public class FrasesController {

    @Autowired
    private FraseService service;

    @GetMapping("/series/frases")
    public FrasesDTO obterFraseAleatoria() {
        return service.obterFraseAleatoria();
    }
}
