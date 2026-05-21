package switch_case;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.Scanner;

/**
 * 22-04-2023 Victor
 */
public class site_switchCase_senha_Desafio_Victor {

    public static void main(String[] args) throws URISyntaxException, IOException {

        int SDGM = 123;
        int site;
        int Senha_case1 = 42442; // senha definida para o case 1
        int Senha_case2 = 4644; // senha definida para o case 2
        int Senha_case3 = 458448; // senha definida para o case 3
        int Senha_case4 = 956965; // senha definida para o case 4
        int Senha_case5 = 660; // senha definida para o case 5
        int Senha_case6 = 404; //0404; // senha definida para o case 6
        int Senha_case7 = 303; //0303; // senha definida para o case 7
        int Senha_case8 = 304; // senha definida para o case 8
        int Senha_case9 = 4505; //04505; // senha definida para o case 9
        int Senha_case10 = 9349; // senha definida para o case 10

        int SDG;
        String site1 = "https://mangalivre.net/ler/our-tyrant-became-young/online/457635/35#/!page36";
        String site2 = "https://mangalivre.net/ler/hachigatsu-kokonoka-boku-wa-kimi-ni-kuwareru-/online/264157/10#/!page0";
        String site3 = "https://mangalivre.net/ler/i-am-the-fated-villain/online/457678/78#/!page0";
        String site4 = "https://mangalivre.net/ler/i-am-the-fated-villain/online/457678/78#/!page0";
        String site5 = "https://mangalivre.net/ler/youngest-son-of-the-swordmaster/online/457548/68#/!page0";
        String site6 = "https://mangalivre.net/ler/tsuki-ga-michibiku-isekai-douchuu/online/457566/64#/!page0";
        String site7 = "https://mangalivre.net/ler/mo-huang-da-guan-jia---magic-emperor/online/457420/379#/!page0";
        String site8 = "https://mangalivre.net/ler/66666-nyeonman-e-hwansaenghan-heugmabeobsa---the-dark-magician-transmigrates-after-66666-years/online/457676/84#/!page0";
        String site9 = "https://mangalivre.net/ler/spy-x-family/online/454627/78#/!page0";
        String site10 = "https://neoxscans.net/manga/seoulst-o-0800_12-n-druid/";

        System.out.println("================MENU SITE==================");
        System.out.println("1 - mangalivre1");
        System.out.println("2 - mangalivre2");
        System.out.println("3 - mangalivre3");
        System.out.println("4 - mangalivre4");
        System.out.println("5 - mangalivre5");
        System.out.println("6 - mangalivre6");
        System.out.println("7 - mangalivre7");
        System.out.println("8 - mangalivre8");
        System.out.println("9 - mangalivre9");
        System.out.println("10 - mangalivre10");

        System.out.println("============================================");
        System.out.print("DIGITE O NUMERO DO SITE :");
        Scanner captura = new Scanner(System.in);
        site = captura.nextInt();

        switch (site) {
            case 1:
                System.out.print("Digite a senha:");
                SDG = captura.nextInt();
                if (SDG == Senha_case1) {
                    System.out.println("mangalivre1");
                    java.awt.Desktop.getDesktop().browse(new java.net.URI(site1));
                } else {
                    System.out.print("Senha Mestre:");
                    SDG = captura.nextInt();
                    if (SDG == SDGM) {
                        System.out.println("mangalivre1");
                        java.awt.Desktop.getDesktop().browse(new java.net.URI(site1));
                    } else {
                        System.out.println("SENHA ERRADA");
                    }
                }
                break;

            case 2:
                System.out.print("Digite a senha:");
                SDG = captura.nextInt();
                if (SDG == Senha_case2) {
                    System.out.println("mangalivre2");
                    java.awt.Desktop.getDesktop().browse(new java.net.URI(site2));
                } else {
                    System.out.print("Senha Mestre:");
                    SDG = captura.nextInt();
                    if (SDG == SDGM) {
                        System.out.println("mangalivre2");
                        java.awt.Desktop.getDesktop().browse(new java.net.URI(site2));
                    } else {
                        System.out.println("SENHA ERRADA");
                    }
                }
                break;

            case 3:
                System.out.print("Digite a senha:");
                SDG = captura.nextInt();
                if (SDG == Senha_case3) {
                    System.out.println("mangalivre3");
                    java.awt.Desktop.getDesktop().browse(new java.net.URI(site3));
                } else {
                    System.out.print("Senha Mestre:");
                    SDG = captura.nextInt();
                    if (SDG == SDGM) {
                        System.out.println("mangalivre3");
                        java.awt.Desktop.getDesktop().browse(new java.net.URI(site3));
                    } else {
                        System.out.println("SENHA ERRADA");
                    }
                }
                break;

            case 4:
                System.out.print("Digite a senha:");
                SDG = captura.nextInt();
                if (SDG == Senha_case4) {
                    System.out.println("mangalivre4");
                    java.awt.Desktop.getDesktop().browse(new java.net.URI(site4));
                } else {
                    System.out.print("Senha Mestre:");
                    SDG = captura.nextInt();
                    if (SDG == SDGM) {
                        System.out.println("mangalivre4");
                        java.awt.Desktop.getDesktop().browse(new java.net.URI(site4));
                    } else {
                        System.out.println("SENHA ERRADA");
                    }
                }
                break;

            case 5:
                System.out.print("Digite a senha:");
                SDG = captura.nextInt();
                if (SDG == Senha_case5) {
                    System.out.println("mangalivre5");
                    java.awt.Desktop.getDesktop().browse(new java.net.URI(site5));
                } else {
                    System.out.print("Senha Mestre:");
                    SDG = captura.nextInt();
                    if (SDG == SDGM) {
                        System.out.println("mangalivre5");
                        java.awt.Desktop.getDesktop().browse(new java.net.URI(site5));
                    } else {
                        System.out.println("SENHA ERRADA");
                    }
                }
                break;

            case 6:
                System.out.print("Digite a senha:");
                SDG = captura.nextInt();
                if (SDG == Senha_case6) {
                    System.out.println("mangalivre6");
                    java.awt.Desktop.getDesktop().browse(new java.net.URI(site6));
                } else {
                    System.out.print("Senha Mestre:");
                    SDG = captura.nextInt();
                    if (SDG == SDGM) {
                        System.out.println("mangalivre6");
                        java.awt.Desktop.getDesktop().browse(new java.net.URI(site6));
                    } else {
                        System.out.println("SENHA ERRADA");
                    }
                }
                break;

            case 7:
                System.out.print("Digite a senha:");
                SDG = captura.nextInt();
                if (SDG == Senha_case7) {
                    System.out.println("mangalivre7");
                    java.awt.Desktop.getDesktop().browse(new java.net.URI(site7));
                } else {
                    System.out.print("Senha Mestre:");
                    SDG = captura.nextInt();
                    if (SDG == SDGM) {
                        System.out.println("mangalivre7");
                        java.awt.Desktop.getDesktop().browse(new java.net.URI(site7));
                    } else {
                        System.out.println("SENHA ERRADA");
                    }
                }
                break;

            case 8:
                System.out.print("Digite a senha:");
                SDG = captura.nextInt();
                if (SDG == Senha_case8) {
                    System.out.println("mangalivre8");
                    java.awt.Desktop.getDesktop().browse(new java.net.URI(site8));
                } else {
                    System.out.print("Senha Mestre:");
                    SDG = captura.nextInt();
                    if (SDG == SDGM) {
                        System.out.println("mangalivre8");
                        java.awt.Desktop.getDesktop().browse(new java.net.URI(site8));
                    } else {
                        System.out.println("SENHA ERRADA");
                    }
                }
                break;

            case 9:
                System.out.print("Digite a senha:");
                SDG = captura.nextInt();
                if (SDG == Senha_case9) {
                    System.out.println("mangalivre9");
                    java.awt.Desktop.getDesktop().browse(new java.net.URI(site9));
                } else {
                    System.out.print("Senha Mestre:");
                    SDG = captura.nextInt();
                    if (SDG == SDGM) {
                        System.out.println("mangalivre9");
                        java.awt.Desktop.getDesktop().browse(new java.net.URI(site9));
                    } else {
                        System.out.println("SENHA ERRADA");
                    }
                }
                break;

            case 10:
                System.out.print("Digite a senha:");
                SDG = captura.nextInt();
                if (SDG == Senha_case10) {
                    System.out.println("mangalivre10");
                    java.awt.Desktop.getDesktop().browse(new java.net.URI(site10));
                } else {
                    System.out.print("Senha Mestre:");
                    SDG = captura.nextInt();
                    if (SDG == SDGM) {
                        System.out.println("mangalivre10");
                        java.awt.Desktop.getDesktop().browse(new java.net.URI(site10));
                    } else {
                        System.out.println("SENHA ERRADA");
                    }
                }
                break;
            default:
                System.out.println("eru");

        }

    }

}
