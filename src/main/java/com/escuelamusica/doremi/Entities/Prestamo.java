package com.escuelamusica.doremi.Entities;

import java.time.LocalDate;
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
public class Prestamo {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;
    
    @NotNull
    @Column(nullable = false)
    private LocalDate fechaPrestamo;

    @NotNull
    @Column(nullable = false)
    private LocalDate fechaDevolucion;

    @NotNull
    @Column(nullable = false)
    private String estado;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "estudiante_id", nullable = true)
    @JsonIgnoreProperties("prestamos")
    private Estudiante estudiante;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "profesor_id", nullable = true)
    @JsonIgnoreProperties("prestamos")
    private Profesor profesor; 

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "instrumento_id", nullable = false)
    @JsonIgnoreProperties("prestamos")
    private Instrumento instrumento; 
}
