// Sofia Petruk - RM556585
package fiap.com.br.cp4_qa;

public class Apdex {

    public float calcularApdex(int satisfatorio, int toleraveis, int frustados) {

        float totalRequests = satisfatorio + toleraveis + frustados;

        float apdexScore = (satisfatorio + (toleraveis / 2f)) / totalRequests;

        return apdexScore;

    }


}
