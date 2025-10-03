package bridge;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EstagiarioTest {

    @Test
    void deveRetornarSalarioEstagiarioComEnsinoMedio() {
        Escolaridade escolaridade = new EnsinoMedio();
        Estagiario estagiario = new Estagiario(1000.0f);
        estagiario.setEscolaridade(escolaridade);
        assertEquals(1000.0f, estagiario.calcularSalario(), 0.01f);
    }

    @Test
    void deveRetornarSalarioEstagiarioComGraduacao() {
        Escolaridade escolaridade = new Graduacao();
        Estagiario estagiario = new Estagiario(1000.0f);
        estagiario.setEscolaridade(escolaridade);
        assertEquals(1000.0f, estagiario.calcularSalario(), 0.01f);
    }

    @Test
    void deveRetornarSalarioEstagiarioComMestrado() {
        Escolaridade escolaridade = new Mestrado();
        Estagiario estagiario = new Estagiario(1000.0f);
        estagiario.setEscolaridade(escolaridade);
        assertEquals(1000.0f, estagiario.calcularSalario(), 0.01f);
    }

    @Test
    void deveRetornarSalarioEstagiarioComDoutorado() {
        Escolaridade escolaridade = new Doutorado();
        Estagiario estagiario = new Estagiario(1000.0f);
        estagiario.setEscolaridade(escolaridade);
        assertEquals(1000.0f, estagiario.calcularSalario(), 0.01f);
    }

}