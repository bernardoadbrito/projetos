package switch_case;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.Scanner;

public class site_switchCase_senha_Desafio {

    /*
    Desafio:
    Criar uma senha Mestre para abrir qualquer site , essa senha deve ser igual para todos os sites
    Lembrando que a senha que foi criada , nao deve ser excluida , ela tambem deve abrir o site para cada caso !
     */
    public static void main(String[] args) throws URISyntaxException, IOException {

        int site;
        int Senha_case1 = 4321; // senha definida para o case 1
        int Senha_case2 = 123; // senha definida para o case 2
        int Senha_case3 = 548; // senha definida para o case 3
        int Senha_case4 = 1258; // senha definida para o case 4
        int Senha_case5 = 9854; // senha definida para o case 5
        int Senha_case6 = 656; // senha definida para o case 6
        int Senha_case7 = 554; // senha definida para o case 7
        int Senha_case8 = 12542; // senha definida para o case 8
        int Senha_case9 = 555; // senha definida para o case 9
        int Senha_case10 = 5698; // senha definida para o case 10

        int SDG;
        String site1 = "https://uol.com.br/";
        String site2 = "https://bol.com.br";
        String site3 = "https://google.com.br/";
        String site4 = "https://evoluasumare.com.br";
        String site5 = "https://youtube.com.br";
        String site6 = "https://github.com/perucello/Artigos-EducaCiencia_FastCode";
        String site7 = "https://github.com/perucello/";
        String site8 = "https://app2.evoluaeducacao.com.br/login";
        String site9 = "https://www.youtube.com/shorts/LzVvK4oGyaM";
        String site10 = "https://terra.com.br";

        System.out.println("================MENU SITE==================");
        System.out.println("1 - Uol");
        System.out.println("2 - Bol");
        System.out.println("3 - Google");
        System.out.println("4 - Evolua");
        System.out.println("5 - Youtube");
        System.out.println("6 - Gith Artigo");
        System.out.println("7 - Gith");
        System.out.println("8 - Evolua app");
        System.out.println("9 - Tatu");
        System.out.println("10 - Terra");
        System.out.println("============================================");
        System.out.print("DIGITE O NUMERO DO SITE :");
        Scanner captura = new Scanner(System.in);
        site = captura.nextInt();

        switch (site) {
            case 1:
                System.out.println("Digite a senha:");
                SDG = captura.nextInt();
                if (SDG == Senha_case1) {
                    System.out.println("ruler 34");
                    java.awt.Desktop.getDesktop().browse(new java.net.URI(site1));
                } else {
                    System.out.println("Senha Incoreta");
                }
                break;
            case 2:
                System.out.println("digite a senha");
                SDG = captura.nextInt();
                if (SDG == Senha_case2) {
                    java.awt.Desktop.getDesktop().browse(new java.net.URI(site2));
                } else {
                    System.out.println("digitou a senha errada");
                }

                break;
            case 3:
                System.out.println("digite a senha");
                SDG = captura.nextInt();
                if (SDG == Senha_case3) {
                    java.awt.Desktop.getDesktop().browse(new java.net.URI(site3));
                } else {
                    System.out.println("digitou a senha errada");
                }
                break;
            case 4:
                System.out.println("digite a senha");
                SDG = captura.nextInt();
                if (SDG == Senha_case4) {
                    java.awt.Desktop.getDesktop().browse(new java.net.URI(site4));
                } else {
                    System.out.println("senha errada");
                }

                break;
            case 5:
                System.out.println("digite a senha");
                SDG = captura.nextInt();
                if (SDG == Senha_case5) {
                    java.awt.Desktop.getDesktop().browse(new java.net.URI(site5));
                } else {
                    System.out.println("senha erada");
                }

                break;
            case 6:
                System.out.println("digite a senha");
                SDG = captura.nextInt();
                if (SDG == Senha_case6) {
                    java.awt.Desktop.getDesktop().browse(new java.net.URI(site6));
                } else {
                    System.out.println("senha erada");
                }

                break;
            case 7:
                System.out.println("digite a senha");
                SDG = captura.nextInt();
                if (SDG == Senha_case7) {
                    java.awt.Desktop.getDesktop().browse(new java.net.URI(site7));
                } else {
                    System.out.println("Senha Errada");
                }

                break;
            case 8:
                System.out.println("digite a senha");
                SDG = captura.nextInt();
                if (SDG == Senha_case8) {
                    java.awt.Desktop.getDesktop().browse(new java.net.URI(site8));
                } else {
                    System.out.println("senha errada");
                }

                break;
            case 9:
                System.out.println("digite a seha");
                SDG = captura.nextInt();
                if (SDG == Senha_case9) {
                    java.awt.Desktop.getDesktop().browse(new java.net.URI(site9));
                } else {
                    System.out.println("senha errada");
                }

                break;
            case 10:
                java.awt.Desktop.getDesktop().browse(new java.net.URI(site10));
                break;
            default:
                System.out.println("ERRO");

                break;
        }

    }
}
