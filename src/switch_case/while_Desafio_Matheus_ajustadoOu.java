package switch_case;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.Scanner;

/**
 * Utilizando clausula "ou" na nossa condição "if"
 */
public class while_Desafio_Matheus_ajustadoOu {

    public static void main(String[] args) throws URISyntaxException, IOException {
        /* PARA REINICIAR COM O WHILE SEM PRECISAR FICAR EXECUTANDO - LOOP*/
        //int operacao = -1;
        int continuar;
        boolean reiniciar = true;

        int site;
        int SenhaDigitada;
        int SenhaMestra = 1234;
        int Senha1 = 12;
        int Senha2 = 123;
        int Senha3 = 234;
        String site1 = "https://app2.evoluaeducacao.com.br/login";
        String site2 = "https://www.google.com.br";
        String site3 = "https://meupc.net/";

        //while (reiniciar) {
        while (reiniciar == true) {
            System.out.println("================MENU SITE==================");
            System.out.println("1 - Evolua");
            System.out.println("2 - Google");
            System.out.println("============================================");
            System.out.print("DIGITE O NUMERO DO SITE :");
            Scanner captura = new Scanner(System.in);
            site = captura.nextInt();

            switch (site) {
                case 1:
                    System.out.print("Digite a senha:");
                    SenhaDigitada = captura.nextInt();
                    if (SenhaDigitada == Senha1 || SenhaDigitada == SenhaMestra) {
                        System.out.println("Evolua");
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
                    System.out.print("Digite a senha:");
                    SenhaDigitada = captura.nextInt();
                    if (SenhaDigitada == Senha2 || SenhaDigitada == SenhaMestra) {
                        System.out.println("Google");
                        java.awt.Desktop.getDesktop().browse(new java.net.URI(site2));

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
                    
                    case 3:
                    System.out.print("Digite a senha:");
                    SenhaDigitada = captura.nextInt();
                    if (SenhaDigitada == Senha3 || SenhaDigitada == SenhaMestra) {
                        System.out.println("Meu PC");
                        java.awt.Desktop.getDesktop().browse(new java.net.URI(site3));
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

                default:
                    System.out.println("Ops ... Opção invalida !");
                    System.out.println("============FIM============");
                    reiniciar = false;

                    break;

            }

        }
    }
}
