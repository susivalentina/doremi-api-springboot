package com.escuelamusica.doremi.Entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity 
@Table(name = "estudiante")
@Data 
@AllArgsConstructor 
@NoArgsConstructor 
public class Estudiante {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;
    
    @NotNull 
    @Column(nullable = false)
    private String tipoDocumento;

    @NotNull 
    @Column(nullable = false)
    private String documento;

    @NotNull 
    @Column(nullable = false)
    private String nombre;

    @NotNull 
    @Column(nullable = false)
    private String apellido;

    @NotNull 
    @Column(nullable = false)
    private String telefono;
    
    private String edad;
    private String correo;

    @NotNull 
    @Column(nullable = false)
    private String estado;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "profesor_id", nullable = true)
    @JsonIgnoreProperties("estudiantes")
    private Profesor profesor;

    @OneToMany (mappedBy = "estudiante", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnoreProperties("Estudiante")
    private java.util.List<Pago> pagos;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "clase_id", nullable = true)
    @JsonIgnoreProperties("estudiantes")
    private Clase clase;

    @ManyToOne (fetch = FetchType.EAGER)
    @JoinColumn(name = "instrumento_id", nullable = true)
    @JsonIgnoreProperties("estudiantes")
    private Instrumento instrumento;

    @ManyToOne (fetch = FetchType.EAGER)
    @JoinColumn(name = "aula_id", nullable = true)
    @JsonIgnoreProperties("estudiantes")
    private Aula aula;

    @OneToMany(mappedBy = "estudiante", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnoreProperties("estudiante")
    private java.util.List<Prestamo> prestamos;
}
