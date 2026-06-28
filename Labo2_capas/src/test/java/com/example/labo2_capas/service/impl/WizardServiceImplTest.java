package com.example.labo2_capas.service.impl;

import com.example.labo2_capas.domain.entity.Wizard;
import com.example.labo2_capas.repository.WizardRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class WizardServiceImplTest {

    @Mock
    private WizardRepository wizardRepository;

    @InjectMocks
    private WizardServiceImpl wizardService;

    private UUID wizardId;
    private Wizard wizard;

    @BeforeEach
    void setUp() {
        wizardId = UUID.randomUUID();

        wizard = new Wizard(
                wizardId,
                "Harry Potter",
                "Gryffindor",
                "Stag",
                false
        );
    }

    @Test
    void shouldCreateWizardSuccessfully() {
        when(wizardRepository.save(wizard))
                .thenReturn(wizard);

        Wizard result = wizardService.createWizard(wizard);

        assertNotNull(result);
        assertEquals(wizardId, result.getId());
        assertEquals("Harry Potter", result.getName());
        assertEquals("Gryffindor", result.getHouse());
        assertEquals("Stag", result.getPatronus());
        assertFalse(result.getIsDeatheater());

        verify(wizardRepository).save(wizard);
    }

    @Test
    void shouldReturnAllWizards() {
        Wizard secondWizard = new Wizard(
                UUID.randomUUID(),
                "Hermione Granger",
                "Gryffindor",
                "Otter",
                false
        );

        when(wizardRepository.findAll())
                .thenReturn(List.of(wizard, secondWizard));

        List<Wizard> result = wizardService.getAllWizards();

        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("Harry Potter", result.get(0).getName());
        assertEquals("Hermione Granger", result.get(1).getName());

        verify(wizardRepository).findAll();
    }

    @Test
    void shouldReturnDeathEaters() {
        Wizard deathEater = new Wizard(
                UUID.randomUUID(),
                "Bellatrix Lestrange",
                "Slytherin",
                "None",
                true
        );

        when(wizardRepository.findByIsDeatheaterTrue())
                .thenReturn(List.of(deathEater));

        List<Wizard> result = wizardService.getDeathEaters();

        assertNotNull(result);
        assertEquals(1, result.size());
        assertTrue(result.get(0).getIsDeatheater());
        assertEquals("Bellatrix Lestrange", result.get(0).getName());

        verify(wizardRepository).findByIsDeatheaterTrue();
    }

    @Test
    void shouldReturnWizardsByPatronus() {
        when(wizardRepository.findByPatronusIgnoreCase("stag"))
                .thenReturn(List.of(wizard));

        List<Wizard> result =
                wizardService.getWizardsByPatronus("stag");

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Stag", result.get(0).getPatronus());

        verify(wizardRepository)
                .findByPatronusIgnoreCase("stag");
    }

    @Test
    void shouldUpdateWizardSuccessfully() {
        Wizard updatedData = new Wizard(
                null,
                "Harry James Potter",
                "Gryffindor",
                "Stag",
                false
        );

        when(wizardRepository.findById(wizardId))
                .thenReturn(Optional.of(wizard));

        when(wizardRepository.save(wizard))
                .thenReturn(wizard);

        Wizard result =
                wizardService.updateWizard(wizardId, updatedData);

        assertNotNull(result);
        assertEquals(wizardId, result.getId());
        assertEquals("Harry James Potter", result.getName());

        verify(wizardRepository).findById(wizardId);
        verify(wizardRepository).save(wizard);
    }

    @Test
    void shouldThrowExceptionWhenUpdatingNonExistingWizard() {
        when(wizardRepository.findById(wizardId))
                .thenReturn(Optional.empty());

        Wizard updatedData = new Wizard(
                null,
                "Unknown Wizard",
                "Unknown",
                "Unknown",
                false
        );

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> wizardService.updateWizard(wizardId, updatedData)
        );

        assertEquals(
                "Wizard not found with id: " + wizardId,
                exception.getMessage()
        );

        verify(wizardRepository).findById(wizardId);
        verify(wizardRepository, never()).save(any(Wizard.class));
    }

    @Test
    void shouldDeleteWizardSuccessfully() {
        when(wizardRepository.findById(wizardId))
                .thenReturn(Optional.of(wizard));

        wizardService.deleteWizard(wizardId);

        verify(wizardRepository).findById(wizardId);
        verify(wizardRepository).delete(wizard);
    }

    @Test
    void shouldThrowExceptionWhenDeletingNonExistingWizard() {
        when(wizardRepository.findById(wizardId))
                .thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> wizardService.deleteWizard(wizardId)
        );

        assertEquals(
                "Wizard not found with id: " + wizardId,
                exception.getMessage()
        );

        verify(wizardRepository).findById(wizardId);
        verify(wizardRepository, never()).delete(any(Wizard.class));
    }
}