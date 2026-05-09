package com.example.labo2_capas.domain.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.UUID;

@Entity
@Table(name = "wizards")
public class Wizard {

    // Unique identifier generated automatically by Hibernate.
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    // Full name of the wizard.
    @Column(nullable = false, length = 100)
    private String name;

    // Hogwarts house to which the wizard belongs.
    @Column(nullable = false, length = 50)
    private String house;

    // Shape or form of the wizard's patronus.
    @Column(nullable = false, length = 80)
    private String patronus;

    // Indicates whether the wizard is a Death Eater.
    @Column(name = "is_deatheater", nullable = false)
    private Boolean isDeatheater;

    public Wizard() {
    }

    public Wizard(UUID id, String name, String house, String patronus, Boolean isDeatheater) {
        this.id = id;
        this.name = name;
        this.house = house;
        this.patronus = patronus;
        this.isDeatheater = isDeatheater;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getHouse() {
        return house;
    }

    public void setHouse(String house) {
        this.house = house;
    }

    public String getPatronus() {
        return patronus;
    }

    public void setPatronus(String patronus) {
        this.patronus = patronus;
    }

    public Boolean getIsDeatheater() {
        return isDeatheater;
    }

    public void setIsDeatheater(Boolean isDeatheater) {
        this.isDeatheater = isDeatheater;
    }
}