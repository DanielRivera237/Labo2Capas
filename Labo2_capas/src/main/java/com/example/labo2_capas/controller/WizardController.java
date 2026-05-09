package com.example.labo2_capas.controller;

import com.example.labo2_capas.domain.entity.Wizard;
import com.example.labo2_capas.service.WizardService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/wizards")
public class WizardController {

    private final WizardService wizardService;

    public WizardController(WizardService wizardService) {
        this.wizardService = wizardService;
    }

    @PostMapping
    public ResponseEntity<Wizard> createWizard(@RequestBody Wizard wizard) {
        Wizard createdWizard = wizardService.createWizard(wizard);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdWizard);
    }

    @GetMapping
    public ResponseEntity<List<Wizard>> getAllWizards() {
        return ResponseEntity.ok(wizardService.getAllWizards());
    }

    @GetMapping("/deatheaters")
    public ResponseEntity<List<Wizard>> getDeathEaters() {
        return ResponseEntity.ok(wizardService.getDeathEaters());
    }

    @GetMapping("/patronus/{patronus}")
    public ResponseEntity<List<Wizard>> getWizardsByPatronus(@PathVariable String patronus) {
        return ResponseEntity.ok(wizardService.getWizardsByPatronus(patronus));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Wizard> updateWizard(@PathVariable UUID id, @RequestBody Wizard wizard) {
        Wizard updatedWizard = wizardService.updateWizard(id, wizard);
        return ResponseEntity.ok(updatedWizard);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteWizard(@PathVariable UUID id) {
        wizardService.deleteWizard(id);
        return ResponseEntity.noContent().build();
    }
}