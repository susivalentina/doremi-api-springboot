package com.escuelamusica.doremi.Entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@AllArgsConstructor 
@NoArgsConstructor 
@Entity 
@Table(name = "aula")
public class Aula {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_aula")
    private Integer idAula;

    @NotNull
    @Column(nullable = false)
    private String nombre;

    @NotNull
    @Column(nullable = false)
    private Integer capacidad;

    @OneToMany(mappedBy = "aula", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnoreProperties("aula")
    @JsonIgnore
    private java.util.List<Clase> clases;

    @OneToMany(mappedBy = "aula", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnoreProperties("aula")
    @JsonIgnore
    private java.util.List<Estudiante> estudiantes;

    @OneToMany (mappedBy = "aula", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnoreProperties("aula")  
    @JsonIgnore
    private java.util.List<Profesor> profesores;
}
