package com.example.labo2_capas.service;

import com.example.labo2_capas.domain.entity.Wizard;

import java.util.List;
import java.util.UUID;

public interface WizardService {

    Wizard createWizard(Wizard wizard);

    List<Wizard> getAllWizards();

    List<Wizard> getDeathEaters();

    List<Wizard> getWizardsByPatronus(String patronus);

    Wizard updateWizard(UUID id, Wizard wizard);

    void deleteWizard(UUID id);
}