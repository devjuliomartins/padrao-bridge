package bridge;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SeniorTest {

    @Test
    void deveRetornarSalarioSerniorComEnsinoMedio() {
        Escolaridade escolaridade = new EnsinoMedio();
        Senior senior = new Senior(12000.0f);
        senior.setEscolaridade(escolaridade);
        assertEquals(12000.0f, senior.calcularSalario(), 0.01f);
    }

    @Test
    void deveRetornarSalarioSeniorComGraduacao() {
        Escolaridade escolaridade = new Graduacao();
        Senior senior = new Senior(12000.0f);
        senior.setEscolaridade(escolaridade);
        assertEquals(13200.0f, senior.calcularSalario(), 0.01f);
    }

    @Test
    void deveRetornarSalarioSerniorComMestrado() {
        Escolaridade escolaridade = new Mestrado();
        Senior senior = new Senior(12000.0f);
        senior.setEscolaridade(escolaridade);
        assertEquals(14400.0f, senior.calcularSalario(), 0.01f);
    }

    @Test
    void deveRetornarSalarioSerniorComDoutorado() {
        Escolaridade escolaridade = new Doutorado();
        Senior senior = new Senior(12000.0f);
        senior.setEscolaridade(escolaridade);
        assertEquals(15600.0f, senior.calcularSalario(), 0.01f);
    }

}