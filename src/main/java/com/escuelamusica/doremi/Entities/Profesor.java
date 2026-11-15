package com.escuelamusica.doremi.Entities;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity 
@Data 
@AllArgsConstructor 
@NoArgsConstructor 
public class Profesor {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column (name = "id")
    private Integer Id;
    
    @NotNull 
    @Column (nullable = false)
    private String tipoDocumento;
    
    @NotNull 
    @Column (nullable = false, unique = true)
    private String documento;

    @NotNull 
    @Column(nullable = false)
    private String nombre;

    @NotNull 
    @Column(nullable = false)
    private String apellido;

    @NotNull 
    @Column(nullable = false)
    private String especialidad;

    @NotNull 
    @Column(nullable = false)
    private String telefono;

    @NotNull 
    @Column(nullable = false)
    private String correo;

    @NotNull 
    @Column(nullable = false)
    private String estado;

    @OneToMany(mappedBy = "profesor", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnoreProperties("profesor")
    private List<Prestamo> prestamos;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "instrumento_id", nullable = true)   
    @JsonIgnoreProperties("profesores")
    private Instrumento instrumento;

    @ManyToOne (fetch = FetchType.EAGER)
    @JoinColumn(name = "aula_id", nullable = true)
    @JsonIgnoreProperties("profesores")
    private Aula aula;

    @OneToMany(mappedBy = "profesor", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnoreProperties("profesor")
    @JsonIgnore
    private List<Clase> clases;

    @OneToMany (mappedBy = "profesor", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnoreProperties("profesor")
    @JsonIgnore
    private List<Estudiante> estudiantes;
}
