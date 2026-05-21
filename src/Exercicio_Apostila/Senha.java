package Exercicio_Apostila;

import java.util.Scanner;

/*
Crie variaveis que receberão numeros para fazer um Calculo.
O Calculo apenas poderá ser feito se voce digitar uma senha.

1 - Voce deve cadastrar uma senha 
2 - Voce deve validar essa senha
3 - Se a senha estiver correta , informar o calculo
4 - Se a senha estiver incorreta, emitir aviso
**/

public class Senha {

    public static void main(String[] args) {
        int senhaMestre;// Mateus
        int senhaTentativa; // Mateus
        double n1;// Mateus
        double n2;// Mateus
        double soma;// Mateus
        
        Scanner captura = new Scanner(System.in); // Mateus

        System.out.println("Cadastre uma senha ( Apenas Números ): "); // Mateus
        senhaMestre = captura.nextInt(); // Mateus

        System.out.println("Digite um número: ");
        n1 = captura.nextDouble();

        System.out.println("Digite outro número: ");
        n2 = captura.nextDouble();
        
        soma = n1 + n2;

        System.out.println("Digite a sua senha para desbloquear a soma: ");
        senhaTentativa = captura.nextInt();
        
        if (senhaTentativa == senhaMestre) // Mateus
        {
            System.out.println("A soma é: " + soma); // Mateus fez retornar Ola
        } // fecha if 
        else 
        {
            System.out.println("Erro! Senha errada!"); // Mateus
        } // fecha else 
        
    }// fecha main
}//fecha classe
