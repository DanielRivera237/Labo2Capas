package com.example.labo2_capas.service;

import com.example.labo2_capas.domain.entity.Wizard;

import java.util.List;
import java.util.UUID;

public interface WizardService {

    Wizard create(Wizard wizard);

    List<Wizard> findAll();

    List<Wizard> findDeatheaters();

    Wizard update(UUID id, Wizard wizard);

    List<Wizard> findByPatronus(String patronus);

    void delete(UUID id);
}