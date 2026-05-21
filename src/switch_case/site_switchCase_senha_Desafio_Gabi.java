package switch_case;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.Scanner;

/**
 * 22-04-2023 Gabriel
 */
public class site_switchCase_senha_Desafio_Gabi {

    public static void main(String[] args) throws URISyntaxException, IOException {

        int site;
        int NGM;
        int NGMS = 123;
        int Senha_case1 = 10;
        int Senha_case2 = 20;
        int Senha_case3 = 30;
        int Senha_case4 = 40;
        int Senha_case5 = 50;
        int Senha_case6 = 60;
        int Senha_case7 = 70;
        int Senha_case8 = 80;
        int Senha_case9 = 90;
        int Senha_case10 = 100;

        String site1 = "https://google.com.br";
        String site2 = "https://evoluasumare.com.br";
        String site3 = "https://betteranime.net/";
        String site4 = "https://mangalivre.net/";
        String site5 = "https://www.youtube.com/";
        String site6 = "https://discord.com/";
        String site7 = "https://www.xbox.com/pt-BR";
        String site8 = "https://www.mmscards.com.br/";
        String site9 = "https://www.microsoft.com/";
        String site10 = "https://store.steampowered.com/";

        System.out.println("====== MENU SITE ======");
        System.out.println("1 - Abrir Google");
        System.out.println("2 - Abrir Evolua");
        System.out.println("3 - Abrir Better Anime");
        System.out.println("4 - Abrir Manga Livre");
        System.out.println("5 - Abrir Youtube");
        System.out.println("6 - Abrir Discord");
        System.out.println("7 - Abrir Xbox");
        System.out.println("8 - Abrir Mms Cards");
        System.out.println("9 - Abrir Microsoft");
        System.out.println("10 - Abrir Steam");
        System.out.println("=======================");

        Scanner captura = new Scanner(System.in);
        System.out.println("Escolha a Opção: ");
        System.out.println("=======================");
        site = captura.nextInt();

        switch (site) {

            case 1:
                System.out.println("Voce está abrindo a opção 1 - Google");
                System.out.println("=======================");
                System.out.println("digite a senha");

                NGM = captura.nextInt();

                if (NGM == Senha_case1) {
                    System.out.println(" Google ");
                    java.awt.Desktop.getDesktop().browse(new java.net.URI(site1));
                } else {
                    System.out.println("=======================");
                    System.out.println("Senha Mestre");
                    NGM = captura.nextInt();
                    if (NGM == NGMS) {
                        System.out.println("Google");
                        java.awt.Desktop.getDesktop().browse(new java.net.URI(site1));
                    } else {
                        System.out.println("======================");
                        System.out.println("Senha Errada");
                    }
                }
                break;

            case 2:
                System.out.println("Voce está abrindo a opção 2 - Evolua");
                System.out.println("=======================");
                System.out.println("digite a senha");

                NGM = captura.nextInt();

                if (NGM == Senha_case2) {
                    System.out.println(" Evolua ");
                    java.awt.Desktop.getDesktop().browse(new java.net.URI(site2));
                } else {
                    System.out.println("=======================");
                    System.out.println("Senha Mestre");
                    NGM = captura.nextInt();
                    if (NGM == NGMS) {
                        System.out.println("Evolua");
                        java.awt.Desktop.getDesktop().browse(new java.net.URI(site2));
                    } else {
                        System.out.println("======================");
                        System.out.println("Senha Errada");
                    }
                }
                break;

            case 3:
                System.out.println("Voce está abrindo a opção 3 - Better Anime");
                System.out.println("=======================");
                System.out.println("digite a senha");

                NGM = captura.nextInt();

                if (NGM == Senha_case3) {
                    System.out.println(" Better Anime ");
                    java.awt.Desktop.getDesktop().browse(new java.net.URI(site3));
                } else {
                    System.out.println("=======================");
                    System.out.println("Senha Mestre");
                    NGM = captura.nextInt();
                    if (NGM == NGMS) {
                        System.out.println(" Better Anime ");
                        java.awt.Desktop.getDesktop().browse(new java.net.URI(site3));
                    } else {
                        System.out.println("======================");
                        System.out.println("Senha Errada");
                    }
                }
                break;
            case 4:
                System.out.println("Voce está abrindo a opção 4 - Manga Livre");
                System.out.println("=======================");
                System.out.println("digite a senha");

                NGM = captura.nextInt();

                if (NGM == Senha_case4) {
                    System.out.println(" Manga Livre ");
                    java.awt.Desktop.getDesktop().browse(new java.net.URI(site4));
                } else {
                    System.out.println("=======================");
                    System.out.println("Senha Mestre");
                    NGM = captura.nextInt();
                    if (NGM == NGMS) {
                        System.out.println("Manga Livre");
                        java.awt.Desktop.getDesktop().browse(new java.net.URI(site4));
                    } else {
                        System.out.println("======================");
                        System.out.println("Senha Errada");
                    }
                }
                break;

            case 5:
                System.out.println("Voce está abrindo a opção 5 - Youtube");
                System.out.println("=======================");
                System.out.println("digite a senha");

                NGM = captura.nextInt();

                if (NGM == Senha_case5) {
                    System.out.println(" Youtube ");
                    java.awt.Desktop.getDesktop().browse(new java.net.URI(site5));
                } else {
                    System.out.println("=======================");
                    System.out.println("Senha Mestre");
                    NGM = captura.nextInt();
                    if (NGM == NGMS) {
                        System.out.println("Youtube");
                        java.awt.Desktop.getDesktop().browse(new java.net.URI(site5));
                    } else {
                        System.out.println("======================");
                        System.out.println("Senha Errada");
                    }
                }
                break;

            case 6:
                System.out.println("Voce está abrindo a opção 6 - Discord");
                System.out.println("=======================");
                System.out.println("digite a senha");

                NGM = captura.nextInt();

                if (NGM == Senha_case6) {
                    System.out.println(" Discord ");
                    java.awt.Desktop.getDesktop().browse(new java.net.URI(site6));
                } else {
                    System.out.println("=======================");
                    System.out.println("Senha Mestre");
                    NGM = captura.nextInt();
                    if (NGM == NGMS) {
                        System.out.println("Discord");
                        java.awt.Desktop.getDesktop().browse(new java.net.URI(site6));
                    } else {
                        System.out.println("======================");
                        System.out.println("Senha Errada");
                    }
                }
                break;

            case 7:
                System.out.println("Voce está abrindo a opção 7 - Xbox");
                System.out.println("=======================");
                System.out.println("digite a senha");

                NGM = captura.nextInt();

                if (NGM == Senha_case7) {
                    System.out.println(" Xbox ");
                    java.awt.Desktop.getDesktop().browse(new java.net.URI(site7));
                } else {
                    System.out.println("=======================");
                    System.out.println("Senha Mestre");
                    NGM = captura.nextInt();
                    if (NGM == NGMS) {
                        System.out.println("Xbox");
                        java.awt.Desktop.getDesktop().browse(new java.net.URI(site7));
                    } else {
                        System.out.println("======================");
                        System.out.println("Senha Errada");
                    }
                }
                break;

            case 8:
                System.out.println("Voce está abrindo a opção 8 - Mms Cards");
                System.out.println("=======================");
                System.out.println("digite a senha");

                NGM = captura.nextInt();

                if (NGM == Senha_case8) {
                    System.out.println(" Mms Cards ");
                    java.awt.Desktop.getDesktop().browse(new java.net.URI(site8));
                } else {
                    System.out.println("=======================");
                    System.out.println("Senha Mestre");
                    NGM = captura.nextInt();
                    if (NGM == NGMS) {
                        System.out.println(" Mms Cards ");
                        java.awt.Desktop.getDesktop().browse(new java.net.URI(site8));
                    } else {
                        System.out.println("======================");
                        System.out.println("Senha Errada");
                    }
                }
                break;

            case 9:
                System.out.println("Voce está abrindo a opção 1 -Microsoft");
                System.out.println("=======================");
                System.out.println("digite a senha");

                NGM = captura.nextInt();

                if (NGM == Senha_case9) {
                    System.out.println(" Microsoft ");
                    java.awt.Desktop.getDesktop().browse(new java.net.URI(site9));
                } else {
                    System.out.println("=======================");
                    System.out.println("Senha Mestre");
                    NGM = captura.nextInt();
                    if (NGM == NGMS) {
                        System.out.println("Microsoft");
                        java.awt.Desktop.getDesktop().browse(new java.net.URI(site9));
                    } else {
                        System.out.println("======================");
                        System.out.println("Senha Errada");
                    }
                }
                break;

            case 10:
                System.out.println("Voce está abrindo a opção 10 - Steam");
                System.out.println("=======================");
                System.out.println("digite a senha");

                NGM = captura.nextInt();

                if (NGM == Senha_case10) {
                    System.out.println(" Steam ");
                    java.awt.Desktop.getDesktop().browse(new java.net.URI(site10));
                } else {
                    System.out.println("=======================");
                    System.out.println("Senha Mestre");
                    NGM = captura.nextInt();
                    if (NGM == NGMS) {
                        System.out.println("Steam");
                        java.awt.Desktop.getDesktop().browse(new java.net.URI(site10));
                    } else {
                        System.out.println("======================");
                        System.out.println("Senha Errada");
                    }
                }
                break;
            default:
                System.out.println("ERRO");

        }
    }
}
