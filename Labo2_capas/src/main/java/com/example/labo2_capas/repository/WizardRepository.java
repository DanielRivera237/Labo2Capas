package com.example.labo2_capas.repository;

import com.example.labo2_capas.domain.entity.Wizard;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface WizardRepository extends JpaRepository<Wizard, UUID> {
    
    List<Wizard> findByIsDeatheaterTrue();

    // Finds wizards by patronus without considering uppercase or lowercase letters.
    List<Wizard> findByPatronusIgnoreCase(String patronus);
}