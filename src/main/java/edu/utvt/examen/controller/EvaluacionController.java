package edu.utvt.examen.controller;

import edu.utvt.examen.data.enities.Evaluacion;
import edu.utvt.examen.data.services.EvaluacionService;
import edu.utvt.examen.dto.EvaluacionRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/evaluaciones")
@RequiredArgsConstructor
public class EvaluacionController {

    private final EvaluacionService evaluacionService;

    @PostMapping
    public Evaluacion crearEvaluacion(@RequestBody EvaluacionRequest request){
        return evaluacionService.crearEvaluacion(request);
    }
}