package calculadora;

import java.util.Scanner; // importamos o Scanner do pacote Utilitarios do Java para capturar dados

public class Calculadora_Continue {

    public static void main(String[] args) {

        double n1; // Primeira entrada para a equação
        double n2; // Segunda entrada para a equação
        double soma; // nossa soma
        double subtracao; // nossa subtracao
        double multiplicacao; // nossa multiplicacao
        double divisao; // nossa divisao

        /**
         * ****************************************************************
         */
        // variaveis para tomar decisao se finaliza ou continua
        int operacao = -1; // decisao 
        int continuar; // para saber se vai continuar com a operação ou nao
        boolean reiniciar = true; // para saber vai iniciar novamente ou nao

        /**
         * ****************************************************************
         */

        /* 1 - while  **/
        while (reiniciar == true) {

            Scanner captura = new Scanner(System.in); // instanciamos o Scanner do pacote de Utilitarios do Java

            /**
             * ****************************************************************
             */
            System.out.println("******************************************");
            System.out.println("Digite o primeiro numero : ");
            n1 = captura.nextDouble();
            System.out.println("Digite o segundo numero : ");
            n2 = captura.nextDouble();

            /**
             * ****************************************************************
             */
            System.out.println("************* CALCULADORA *************");
            System.out.println("1 - Soma");
            System.out.println("2 - Subtração");
            System.out.println("3 - Divisão");
            System.out.println("4 - Multiplicação");
            System.out.println("******************************************");

            System.out.println("Digite a operação: ");
            operacao = captura.nextInt();// caputra a opção digitada 

            System.out.println("Voce digitou " + operacao);
            System.out.println("******************************************");

            /**
             * ****************************************************************
             */
            if (operacao == 1) {
                soma = n1 + n2;
                System.out.println("Resultado da soma : " + soma);
            }// fechando bloco de execução da condição IF = 1
            /**
             * ****************************************************************
             */
            if (operacao == 2) {
                subtracao = n1 - n2;
                System.out.println("Resultado da subtração : " + subtracao);
            }// fechando bloco de execução da condição IF = 2
            /**
             * ****************************************************************
             */
            if (operacao == 3) {
                divisao = n1 / n2;
                System.out.println("Resultado da divisão : " + divisao);
            }// fechando bloco de execução da condição IF = 3
            /**
             * ****************************************************************
             */
            if (operacao == 4) {
                multiplicacao = n1 * n2;
                System.out.println("Resultado da multiplicação : " + multiplicacao);
            }// fechando bloco de execução da condição IF = 4

            /**
             * ****************************************************************
             */
            System.out.println("******************************************");
            System.out.println("Digite a opção para continuar ou sair : ");
            System.out.println("1 - para continuar");
            System.out.println("2 - para sair");
            continuar = captura.nextInt();

            System.out.println("******************************************");

            if (continuar == 1) {
                operacao = -1;
                System.out.println("Vamos continuar manoooooooooooo ......");

            } else {
                reiniciar = false;
                System.out.println("Tchau manoooooooooooo ........");
            }
            /**
             * ****************************************************************
             */

        }// fecha o primeiro while

    } // FIM DO METODO MAIN - NOSSA MAE

} // FIM DA CLASSE
