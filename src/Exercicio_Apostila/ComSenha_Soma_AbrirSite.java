package Exercicio_Apostila;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.Scanner;

/*
Crie variaveis que receberão numeros para fazer um Calculo.
O Calculo apenas poderá ser feito se voce digitar uma senha.

1 - Voce deve cadastrar uma senha 
2 - Voce deve validar essa senha
3 - Se a senha estiver correta , informar o calculo e abrir o site da Evolua
4 - Se a senha estiver incorreta, emitir aviso
**/

public class ComSenha_Soma_AbrirSite {

    public static void main(String[] args) throws URISyntaxException, IOException {
        int senhaMestre, senhaTentativa;
        double n1, n2, soma;

        String site = "https://evoluasumare.com.br/";

        Scanner captura = new Scanner(System.in);

        //System.out.println("Digite o site: ");
        //site = captura.next(); // capturando o site digitado na tela
        
        System.out.println("Cadastre uma senha ( Apenas Números ): ");
        senhaMestre = captura.nextInt();

        System.out.println("Digite um número: ");
        n1 = captura.nextDouble();

        System.out.println("Digite outro número: ");
        n2 = captura.nextDouble();
        
        soma = n1 + n2;

        System.out.println("Digite a sua senha para desbloquear: ");
        senhaTentativa = captura.nextInt();

        if (senhaTentativa == senhaMestre) 
        {
            System.out.println("A soma é: " + soma);
            System.out.println("Parabens, abrindo o site " + site);
            java.awt.Desktop.getDesktop().browse(new java.net.URI(site));
        } // fecha if
        else 
        {
            System.out.println("Erro! Senha errada!");
        }//fecha else
    }//fecha main
}//fecha classe
