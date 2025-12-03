package com.example.screemfrases.service;

import com.example.screemfrases.dto.FrasesDTO;
import com.example.screemfrases.model.Frases;
import com.example.screemfrases.repository.FrasesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;


@Service
public class FraseService {

    @Autowired
    public FrasesRepository repository;

    public FrasesDTO obterFraseAleatoria() {
        Frases frases = repository.fraseAleatoria();
        return new FrasesDTO(frases.getTitulo(),frases.getFrase(),frases.getPersonagem(),frases.getPoster());
    }
}
