package com.example.needforspeed.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Entity
@Table(name = "drivers")
public class Driver {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O nome do piloto é obrigatório.")
    private String name;

    @NotBlank(message = "A equipe é obrigatória.")
    private String team;

    @NotNull(message = "A idade é obrigatória.")
    @Positive(message = "A idade deve ser um número positivo.")
    private Integer age;

    // Construtores
    public Driver() {}

    public Driver(String name, String team, Integer age) {
        this.name = name;
        this.team = team;
        this.age = age;
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getTeam() { return team; }
    public void setTeam(String team) { this.team = team; }

    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }
}