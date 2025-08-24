// Sofia Petruk - RM556585

package fiap.com.br.cp4_qa.test;

import fiap.com.br.cp4_qa.Apdex;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CalculadoraTest {

    private Apdex apdex = new Apdex();

    private static int totalAmostras = 556585;


    @BeforeEach
    public void startApdex() {
        apdex = new Apdex();
    }

    @Test
    public void validarApdexExcelente() {

        int satisfatorio = 556585;
        int toleraveis = 0;
        int frustados = (totalAmostras - satisfatorio) - toleraveis;


        float score = apdex.calcularApdex(satisfatorio, toleraveis, frustados);


        Assertions.assertEquals(1, score, 0.001);
    }

    @Test
    public void validarApdexBom() {

        int satisfatorio = 434116;
        int toleraveis = 122469;
        int frustados = (totalAmostras - satisfatorio) - toleraveis;


        float score = apdex.calcularApdex(satisfatorio, toleraveis, frustados);

        Assertions.assertEquals(0.89, score, 0.001);
    }

    @Test
    public void validarApdexRaozavel() {

        int satisfatorio = 333951;
        int toleraveis = 222634;
        int frustados = (totalAmostras - satisfatorio) - toleraveis;


        float score = apdex.calcularApdex(satisfatorio, toleraveis, frustados);

        Assertions.assertEquals(0.80, score, 0.001);
    }

    @Test
    public void validarRuim() {

        int satisfatorio = 200000;
        int toleraveis = 256770;
        int frustados = (totalAmostras - satisfatorio) - toleraveis;


        float score = apdex.calcularApdex(satisfatorio, toleraveis, frustados);

        Assertions.assertEquals(0.59, score, 0.001);
    }

    @Test
    public void validarInaceitável() {

        int satisfatorio = 200000;
        int toleraveis = 112058;
        int frustados = (totalAmostras - satisfatorio) - toleraveis;


        float score = apdex.calcularApdex(satisfatorio, toleraveis, frustados);

        Assertions.assertEquals(0.46, score, 0.001);
    }


}
