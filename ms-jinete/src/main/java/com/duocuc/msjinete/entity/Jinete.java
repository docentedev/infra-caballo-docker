package com.duocuc.msjinete.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "jinetes")
public class Jinete {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private Long caballoId;

    private Integer carrerasGanadas;

    public Jinete() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Long getCaballoId() { return caballoId; }
    public void setCaballoId(Long caballoId) { this.caballoId = caballoId; }

    public Integer getCarrerasGanadas() { return carrerasGanadas; }
    public void setCarrerasGanadas(Integer carrerasGanadas) { this.carrerasGanadas = carrerasGanadas; }
}
