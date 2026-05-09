package com.example.labo2_capas.service.impl;

import com.example.labo2_capas.domain.entity.Wizard;
import com.example.labo2_capas.repository.WizardRepository;
import com.example.labo2_capas.service.WizardService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class WizardServiceImpl implements WizardService {

    private final WizardRepository wizardRepository;

    public WizardServiceImpl(WizardRepository wizardRepository) {
        this.wizardRepository = wizardRepository;
    }

    @Override
    public Wizard createWizard(Wizard wizard) {
        return wizardRepository.save(wizard);
    }

    @Override
    public List<Wizard> getAllWizards() {
        return wizardRepository.findAll();
    }

    @Override
    public List<Wizard> getDeathEaters() {
        return wizardRepository.findByIsDeatheaterTrue();
    }

    @Override
    public List<Wizard> getWizardsByPatronus(String patronus) {
        return wizardRepository.findByPatronusIgnoreCase(patronus);
    }

    @Override
    public Wizard updateWizard(UUID id, Wizard wizard) {
        Wizard existingWizard = findWizardOrThrow(id);

        existingWizard.setName(wizard.getName());
        existingWizard.setHouse(wizard.getHouse());
        existingWizard.setPatronus(wizard.getPatronus());
        existingWizard.setIsDeatheater(wizard.getIsDeatheater());

        return wizardRepository.save(existingWizard);
    }

    @Override
    public void deleteWizard(UUID id) {
        Wizard existingWizard = findWizardOrThrow(id);
        wizardRepository.delete(existingWizard);
    }

    private Wizard findWizardOrThrow(UUID id) {
        return wizardRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Wizard not found with id: " + id));
    }
}