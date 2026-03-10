package edu.utvt.examen;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(classes = ExamenApplication.class)
class ExamenApplicationTests {

    @Test
    void calcularPuntajeFinal() {

        int r1 = 5;
        int r2 = 4;
        int r3 = 5;

        double puntaje = (r1 + r2 + r3) / 3.0;

        assertEquals(4.67, Math.round(puntaje * 100.0) / 100.0);

    }
}
