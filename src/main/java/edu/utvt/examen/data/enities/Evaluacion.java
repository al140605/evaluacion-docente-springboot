package edu.utvt.examen.data.enities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Evaluacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Estudiante evaluador;

    @ManyToOne
    private Docente evaluado;

    private Integer respuesta1;
    private Integer respuesta2;
    private Integer respuesta3;

    private Double puntajeFinal;
}
