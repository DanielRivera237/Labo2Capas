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
    public Wizard create(Wizard wizard) {
        return wizardRepository.save(wizard);
    }

    @Override
    public List<Wizard> findAll() {
        return wizardRepository.findAll();
    }

    @Override
    public List<Wizard> findDeatheaters() {
        return wizardRepository.findByIsDeatheaterTrue();
    }

    @Override
    public Wizard update(UUID id, Wizard wizard) {
        Wizard existingWizard = wizardRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Wizard not found with id: " + id));

        existingWizard.setName(wizard.getName());
        existingWizard.setHouse(wizard.getHouse());
        existingWizard.setPatronus(wizard.getPatronus());
        existingWizard.setIsDeatheater(wizard.getIsDeatheater());

        return wizardRepository.save(existingWizard);
    }

    @Override
    public List<Wizard> findByPatronus(String patronus) {
        return wizardRepository.findByPatronusIgnoreCase(patronus);
    }

    @Override
    public void delete(UUID id) {
        Wizard existingWizard = wizardRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Wizard not found with id: " + id));

        wizardRepository.delete(existingWizard);
    }
}