package calculadora;

import java.util.Scanner; // Scanner responsavel por capturar dados na tela

public class CalculadoraComScanner2 {

    public static void main(String[] args) {

        /*------------------------------------------------------------*/
        // criando variaveis para receber os numeros de entrada
        double primeiroNumero;
        double segundoNumero;

        // definindo operação
        double soma;
        double subtracao;
        double divisao;
        double multiplicacao;

        // Regra
        int operacao; // regra para selecionar qual operação iremos usar (Soma,Divisao,MUltiplicacao,Subtracao

        Scanner captura = new Scanner(System.in);

        /*------------------------------------------------------------*/
        System.out.println("******** CALCULADORA JAVA SABADO ********");

        System.out.println("Por favor querido, digite o primeiro numero: ");
        primeiroNumero = captura.nextDouble(); // vai receber o valor digitado e guardar na variavel
        //System.out.println("Imprimindo numero capturado : " + primeiroNumero);

        System.out.println("Por favor, digite agora o segundo numero: ");
        segundoNumero = captura.nextDouble();

        //System.out.println("Imprimindo primeiro numero capturado: " + primeiroNumero);
        //System.out.println("imprimindo segundo numero capturado " + segundoNumero);
        
        // Layout de Operação para a Pessoa escolher a operação a ser utilizada
        System.out.println("*************************************");
        System.out.println("Qual operação deseja realizar?");
        System.out.println("Escolha uma das opções por favor !");
        System.out.println("*************************************");
        System.out.println("1 - Soma");
        System.out.println("2 - Subtração");
        System.out.println("3 - Divisão");
        System.out.println("4 - Multiplicação");
        System.out.println("*************************************");

        // Regra da aplicação
        operacao = captura.nextInt(); // recebendo a opção do cidadão
        System.out.println("Você escolheu a opção " + operacao);
        System.out.println("*************************************");

        if (operacao == 1) {
            soma = primeiroNumero + segundoNumero;
            System.out.println("A soma é igual = " + soma);
        }
        if (operacao == 2) {
            subtracao = primeiroNumero - segundoNumero;
            System.out.println("A subtracao é igual = " + subtracao);
        }
        if (operacao == 3) {
            divisao = primeiroNumero / segundoNumero;
            System.out.println("A divisão é igual = " + divisao);
        }
        if (operacao == 4) {
            multiplicacao = primeiroNumero * segundoNumero;
            System.out.println("A multiplicação é igual = " + multiplicacao);
        }
        else
        {
            System.out.println("voce digitou opção errada");
        }

       /* // ou criamos uma segunda condição
        if (operacao != 1 || operacao != 2 || operacao != 3 || operacao != 4) {
            System.out.println("Você digitou operação errada");
        }*/

    }
}
