package switch_case;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.Scanner;

public class site_switchCase_senha_2 {

    /*
    Projeto criado pelo Vitor e Gabriel 15/04/2023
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
        String site1 = "https://rule34.xxx/";
        String site2 = "https://krunker.io/";
        String site3 = "https://meupc.net/";
        String site4 = "https://www.jezzamon.com/checkboxes/";
        String site5 = "https://lab.nationalmedals.org/gravity.php";
        String site6 = "https://zoomquilt.org/";
        String site7 = "https://lines.chromeexperiments.com/";
        String site8 = "https://app2.evoluaeducacao.com.br/login";
        String site9 = "https://www.youtube.com/shorts/LzVvK4oGyaM";
        String site10 = "https://mope.io/";

        System.out.println("================MENU SITE==================");
        System.out.println("1 - Ruler 34");
        System.out.println("2 - Krunker");
        System.out.println("3 - Monte seu pc");
        System.out.println("4 - Caixa");
        System.out.println("5 - universo");
        System.out.println("6 - Zoom");
        System.out.println("7 - Linha");
        System.out.println("8 - Evolua");
        System.out.println("9 - Tatu");
        System.out.println("10 - Mope");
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
                    System.out.println("Krunker");
                    java.awt.Desktop.getDesktop().browse(new java.net.URI(site2));
                } else {
                    System.out.println("digitou a senha errada");
                }

                break;
            case 3:
                System.out.println("digite a senha");
                SDG = captura.nextInt();
                if (SDG == Senha_case3) {
                    System.out.println("Monte seu pc");
                    java.awt.Desktop.getDesktop().browse(new java.net.URI(site3));
                } else {
                    System.out.println("digitou a senha errada");
                }
                break;
            case 4:
                System.out.println("digite a senha");
                SDG = captura.nextInt();
                if (SDG == Senha_case4) {
                    System.out.println("Caixa");
                    java.awt.Desktop.getDesktop().browse(new java.net.URI(site4));
                } else {
                    System.out.println("senha errada");
                }

                break;
            case 5:
                System.out.println("digite a senha");
                SDG = captura.nextInt();
                if (SDG == Senha_case5) {
                    System.out.println("universo");
                    java.awt.Desktop.getDesktop().browse(new java.net.URI(site5));
                } else {
                    System.out.println("senha erada");
                }

                break;
            case 6:
                System.out.println("digite a senha");
                SDG = captura.nextInt();
                if (SDG == Senha_case6) {
                    System.out.println("Zoom");
                    java.awt.Desktop.getDesktop().browse(new java.net.URI(site6));
                } else {
                    System.out.println("senha erada");
                }

                break;
            case 7:
                System.out.println("digite a senha");
                SDG = captura.nextInt();
                if (SDG == Senha_case7) {
                    System.out.println("Linha");
                    java.awt.Desktop.getDesktop().browse(new java.net.URI(site7));
                } else {
                    System.out.println("Senha Errada");
                }

                break;
            case 8:
                System.out.println("digite a senha");
                SDG = captura.nextInt();
                if (SDG == Senha_case8) {
                    System.out.println("Evolua");
                    java.awt.Desktop.getDesktop().browse(new java.net.URI(site8));
                } else {
                    System.out.println("senha errada");
                }

                break;
            case 9:
                System.out.println("digite a seha");
                SDG = captura.nextInt();
                if (SDG == Senha_case9) {
                    System.out.println("Tatu");
                    java.awt.Desktop.getDesktop().browse(new java.net.URI(site9));
                } else {
                    System.out.println("senha errada");
                }

                break;
            case 10:
                System.out.println("Mope");
                java.awt.Desktop.getDesktop().browse(new java.net.URI(site10));
                break;
            default:
                System.out.println("ERRO");

                break;
        }

    }
}
