package com.escuelamusica.doremi.Entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity 
@Table(name = "instrumento")
@Data 
@AllArgsConstructor 
@NoArgsConstructor 
public class Instrumento {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @NotNull 
    @Column(nullable = false)
    private String nombre;

    @NotNull 
    @Column(nullable = false)
    private String tipo;

    @NotNull 
    @Column(nullable = false)
    private String estado;

    @NotNull 
    @Column(nullable = false)
    private Integer cantidad;

    @OneToMany(mappedBy = "instrumento", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnoreProperties("instrumento")
    @JsonIgnore
    private java.util.List<Estudiante> estudiantes;

    @OneToMany(mappedBy = "instrumento", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnoreProperties("instrumento")
    @JsonIgnore
    private java.util.List<Profesor> profesores;

    @OneToMany(mappedBy = "instrumento", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnoreProperties("instrumento")
    @JsonIgnore
    private java.util.List<Prestamo> prestamos;
}
