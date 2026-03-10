package edu.utvt.examen.dto;


public record EvaluacionRequest(

        Long estudianteId,
        Long docenteId,

        int respuesta1,
        int respuesta2,
        int respuesta3,

        String comentario

) {}