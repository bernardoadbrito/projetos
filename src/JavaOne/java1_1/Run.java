package JavaOne.java1_1;

public class Run {

    /* Main executar */
    public static void main(String[] args) {
        int valorA = 5;
        int valorB = 2;

        Somar somar = new Somar();
        somar.calculo(5, 2); // PASSANDO OS VALORES
        somar.calculo(valorA, valorB); // DEFINIDOS POR VARIAVEL
        somar.calculo(valorB, valorA); // DEFINIDOS POR VARIAVEL

        Subtrair subtrair = new Subtrair();
        subtrair.calculo(5, 2); // PASSANDO OS VALORES
        subtrair.calculo(valorA, valorB); // DEFINIDOS POR VARIAVEL
        subtrair.calculo(valorB, valorA); // DEFINIDOS POR VARIAVEL

        Multiplicar multiplicar = new Multiplicar();
        multiplicar.calculo(5, 2); // PASSANDO OS VALORES
        multiplicar.calculo(valorA, valorB); // DEFINIDOS POR VARIAVEL
        multiplicar.calculo(valorB, valorA); // DEFINIDOS POR VARIAVEL

        Dividir dividir = new Dividir();
        dividir.calculo(5, 2); // PASSANDO OS VALORES
        multiplicar.calculo(valorA, valorB); // DEFINIDOS POR VARIAVEL
        multiplicar.calculo(valorB, valorA); // DEFINIDOS POR VARIAVEL

    }// fecha Main
}// fecha classe de executar
