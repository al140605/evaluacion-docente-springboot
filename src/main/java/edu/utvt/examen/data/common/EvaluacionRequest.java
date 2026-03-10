package edu.utvt.examen.data.common;

public class EvaluacionRequest {
    private Long estudianteId;
    private Long docenteId;
    private int respuesta1;
    private int respuesta2;
    private int respuesta3;

    public EvaluacionRequest() {}

    public EvaluacionRequest(Long estudianteId, Long docenteId, int respuesta1, int respuesta2, int respuesta3) {
        this.estudianteId = estudianteId;
        this.docenteId = docenteId;
        this.respuesta1 = respuesta1;
        this.respuesta2 = respuesta2;
        this.respuesta3 = respuesta3;
    }

    public Long estudianteId() {
        return estudianteId;
    }

    public Long docenteId() {
        return docenteId;
    }

    public int respuesta1() {
        return respuesta1;
    }

    public int respuesta2() {
        return respuesta2;
    }

    public int respuesta3() {
        return respuesta3;
    }
}
