package switch_case;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.Scanner;

public class Switch_Case_Ou {

    public static void main(String[] args) throws URISyntaxException, IOException {

        int continuar;
        boolean reiniciar = true;

        int siteCapturado;
        int senhaDigitada;
        int senhaMestra = 1234;
        /* senha 1 e site1*/
        int senha1 = 12;
        String site1 = "https://google.com.br";

        while (true) {
            System.out.println("********** MENU **********");
            System.out.println("1 - Google");
            System.out.println("**************************");

            System.out.print("Digite o numero do site: ");

            Scanner captura = new Scanner(System.in);
            siteCapturado = captura.nextInt();

            switch (siteCapturado) {
                case 1:
                    System.out.print("Digite a senha: ");
                    senhaDigitada = captura.nextInt();

                    if (senhaDigitada == senha1 || senhaDigitada == senhaMestra) {
                        java.awt.Desktop.getDesktop().browse(new java.net.URI(site1));
                    } else {
                        System.out.println("Senha errada !");
                        System.out.println("Deseja continuar?");
                        System.out.println("SIM = 1");
                        System.out.println("NÃO = 2");
                        System.out.print("Digite:");
                        continuar = captura.nextInt();
                        if (continuar == 1) {
                            reiniciar = true;
                            System.out.println("Novo:");

                        } else {
                            reiniciar = false;
                            System.out.println("============FIM============");
                        }
                    }

                    break;

                case 2:

                    break;

                /*Quando nao for nenhuma acima*/
                default:
                    System.out.println();
                    System.out.println("Opaaaaaa Opção Invalida !!!");
                    System.out.println("Saindoooooooooo ");
                    reiniciar = false;

            }//fim switch

        }// fim while

    }// fim main

}// fim classe
