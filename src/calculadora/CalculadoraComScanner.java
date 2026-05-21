package calculadora;

import java.util.Scanner;

public class CalculadoraComScanner {

    public static void main(String[] args) {

        //Variaveis
        double n1, n2; // variaveis de entrada N1 primeira vairavel | n2 = segunda variavel
        double soma;
        double divisao;
        double multiplicacao;
        double subtracao;

        int operacao;  // para validar a operação da calculadora

        //Scanner
        Scanner captura = new Scanner(System.in);

        //Cabeçalho da nossa calculadora        
        System.out.println("========== Calculadora ========= ");
        System.out.println("Digite um número: ");
        n1 = captura.nextDouble();   // vai receber a variavel 1
        System.out.println("Digite outro número: ");
        n2 = captura.nextDouble();  // vai receber a variavel 2

        //Perguntar qual a nossa operação
        System.out.println("Que operação deseja realizar ? "); 
        System.out.println("1 - Soma");
        System.out.println("2 - Subtracao");
        System.out.println("3 - Divisão");
        System.out.println("4 - Multiplicação");

        System.out.print("Digite um número da operação:");
        operacao = captura.nextInt();

        //  SOMA
        if (operacao == 1) {
            soma = n1 + n2;
            System.out.println("A soma é: " + soma);
        }
        // SUBTRAÇÃO
        if (operacao == 2) {
            subtracao = n1 - n2;
            System.out.println("A subtração é: " + subtracao);
        }
        // DIVISÃO
        if (operacao == 3) {
            divisao = n1 / n2;
            System.out.println("A divisão é: " + divisao);
        }
        // MULTIPLICAÇÃO
        if (operacao == 4) {
            multiplicacao = n1 * n2;
            System.out.println("A soma é: " + multiplicacao);
        }
    }
}
