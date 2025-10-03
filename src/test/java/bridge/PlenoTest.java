package bridge;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PlenoTest {

    @Test
    void deveRetornarSalarioPlenoComEnsinoMedio() {
        Escolaridade escolaridade = new EnsinoMedio();
        Pleno pleno = new Pleno(50.0f);
        pleno.setEscolaridade(escolaridade);
        pleno.setPontosDemandas(50);
        assertEquals(2500.0f, pleno.calcularSalario(), 0.01f);
    }

    @Test
    void deveRetornarSalarioPlenoComGraduacao() {
        Escolaridade escolaridade = new Graduacao();
        Pleno pleno = new Pleno(50.0f);
        pleno.setEscolaridade(escolaridade);
        pleno.setPontosDemandas(50);
        assertEquals(2750.0f, pleno.calcularSalario(), 0.01f);
    }

    @Test
    void deveRetornarSalarioPlenoComMestrado() {
        Escolaridade escolaridade = new Mestrado();
        Pleno pleno = new Pleno(50.0f);
        pleno.setEscolaridade(escolaridade);
        pleno.setPontosDemandas(50);
        assertEquals(3000.0f, pleno.calcularSalario(), 0.01f);
    }

    @Test
    void deveRetornarSalarioPlenoComDoutorado() {
        Escolaridade escolaridade = new Doutorado();
        Pleno pleno = new Pleno(50.0f);
        pleno.setEscolaridade(escolaridade);
        pleno.setPontosDemandas(50);
        assertEquals(3250.0f, pleno.calcularSalario(), 0.01f);
    }

}