package edu.utvt.examen.data.services;

import edu.utvt.examen.data.enities.Docente;
import edu.utvt.examen.data.enities.Estudiante;
import edu.utvt.examen.data.enities.Evaluacion;
import edu.utvt.examen.data.repositories.DocenteRepository;
import edu.utvt.examen.data.repositories.EstudianteRepository;
import edu.utvt.examen.data.repositories.EvaluacionRepository;
import edu.utvt.examen.dto.EvaluacionRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EvaluacionService {

    private final EvaluacionRepository evaluacionRepository;
    private final EstudianteRepository estudianteRepository;
    private final DocenteRepository docenteRepository;

    public Evaluacion crearEvaluacion(EvaluacionRequest request){

        Estudiante estudiante = estudianteRepository.findById(request.estudianteId()).orElseThrow();
        Docente docente = docenteRepository.findById(request.docenteId()).orElseThrow();

        double promedio = (request.respuesta1() +
                request.respuesta2() +
                request.respuesta3()) / 3.0;

        Evaluacion evaluacion = new Evaluacion();

        evaluacion.setEvaluador(estudiante);
        evaluacion.setEvaluado(docente);
        evaluacion.setRespuesta1(request.respuesta1());
        evaluacion.setRespuesta2(request.respuesta2());
        evaluacion.setRespuesta3(request.respuesta3());
        evaluacion.setPuntajeFinal(promedio);

        return evaluacionRepository.save(evaluacion);
    }
}