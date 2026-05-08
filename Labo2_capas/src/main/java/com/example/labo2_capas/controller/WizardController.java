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
    public ResponseEntity<Wizard> create(@RequestBody Wizard wizard) {
        Wizard createdWizard = wizardService.create(wizard);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdWizard);
    }

    @GetMapping
    public ResponseEntity<List<Wizard>> findAll() {
        return ResponseEntity.ok(wizardService.findAll());
    }

    @GetMapping("/deatheaters")
    public ResponseEntity<List<Wizard>> findDeatheaters() {
        return ResponseEntity.ok(wizardService.findDeatheaters());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Wizard> update(@PathVariable UUID id, @RequestBody Wizard wizard) {
        return ResponseEntity.ok(wizardService.update(id, wizard));
    }

    @GetMapping("/patronus/{patronus}")
    public ResponseEntity<List<Wizard>> findByPatronus(@PathVariable String patronus) {
        return ResponseEntity.ok(wizardService.findByPatronus(patronus));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        wizardService.delete(id);
        return ResponseEntity.noContent().build();
    }
}