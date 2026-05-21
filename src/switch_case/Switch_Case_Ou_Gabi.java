package switch_case;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.Scanner;

/**
 * @author Gabriel 13/05/2023
 */
public class Switch_Case_Ou_Gabi {

    public static void main(String[] args) throws URISyntaxException, IOException {

        int continuar;
        boolean reiniciar = true;

        int site;
        int SDG;
        int SDGM = 1234;
        int Senha1 = 10;
        int Senha2 = 20;
        int Senha3 = 30;
        int Senha4 = 40;
        int Senha5 = 50;
        int Senha6 = 60;
        int Senha7 = 70;
        int Senha8 = 80;
        int Senha9 = 90;
        int Senha10 = 100;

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

        while (reiniciar == true) {

            System.out.println("================MENU SITE==================");
            System.out.println("1 - Gogle ");
            System.out.println("2 - Evolua");
            System.out.println("3 - Better Anime");
            System.out.println("4 - Manga Livre");
            System.out.println("5 - Youtube");
            System.out.println("6 - Discord");
            System.out.println("7 - Xbox");
            System.out.println("8 - Mms Cards");
            System.out.println("9 - Microsoft");
            System.out.println("10 - Steam");
            System.out.println("============================================");
            System.out.print("DIGITE O NUMERO DO SITE :");
            Scanner captura = new Scanner(System.in);

            site = captura.nextInt();

            switch (site) {
                case 1:
                    System.out.print("Digite a senha:");
                    SDG = captura.nextInt();
                    if (SDG == Senha1 || SDG == SDGM) {
                        System.out.println("Google");
                        java.awt.Desktop.getDesktop().browse(new java.net.URI(site1));
                        System.out.println("DESEJA ESCOLHER OUTRA OPÇÃO?");
                        System.out.println("SIM = 1");
                        System.out.println("NÃO = 2");
                        System.out.print("Digite:");
                        continuar = captura.nextInt();
                        if (continuar == 1) {
                            reiniciar = true;
                        } else {
                            reiniciar = false;
                            System.out.println("============FIM============");
                        }
                    } else {
                        System.out.println("SENHA INCORETA");
                        System.out.println("DESEJA TENTAR NOVAMENTE");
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
                    SDG = captura.nextInt();
                    if (SDG == Senha2 || SDG == SDGM) {
                        System.out.println("Evolua");
                        java.awt.Desktop.getDesktop().browse(new java.net.URI(site2));
                        System.out.println("DESEJA ESCOLHER OUTRA OPÇÃO?");
                        System.out.println("SIM = 1");
                        System.out.println("NÃO = 2");
                        System.out.print("Digite:");
                        continuar = captura.nextInt();
                        if (continuar == 1) {
                        } else {
                            reiniciar = false;
                            System.out.println("============FIM============");
                        }
                    } else {
                        System.out.println("SENHA INCORETA");
                        System.out.println("DESEJA TENTAR NOVAMENTE");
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
                    SDG = captura.nextInt();
                    if (SDG == Senha3 || SDG == SDGM) {
                        System.out.println("Better Anime");
                        java.awt.Desktop.getDesktop().browse(new java.net.URI(site3));
                        System.out.println("DESEJA ESCOLHER OUTRA OPÇÃO?");
                        System.out.println("SIM = 1");
                        System.out.println("NÃO = 2");
                        System.out.print("Digite:");
                        continuar = captura.nextInt();
                        if (continuar == 1) {
                        } else {
                            reiniciar = false;
                            System.out.println("============FIM============");
                        }
                    } else {
                        System.out.println("SENHA INCORETA");
                        System.out.println("DESEJA TENTAR NOVAMENTE");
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
                case 4:
                    System.out.print("Digite a senha:");
                    SDG = captura.nextInt();
                    if (SDG == Senha4 || SDG == SDGM) {
                        System.out.println("Manga Livre");
                        java.awt.Desktop.getDesktop().browse(new java.net.URI(site4));
                        System.out.println("DESEJA ESCOLHER OUTRA OPÇÃO?");
                        System.out.println("SIM = 1");
                        System.out.println("NÃO = 2");
                        System.out.print("Digite:");
                        continuar = captura.nextInt();
                        if (continuar == 1) {
                        } else {
                            reiniciar = false;
                            System.out.println("============FIM============");
                        }
                    } else {
                        System.out.println("SENHA INCORETA");
                        System.out.println("DESEJA TENTAR NOVAMENTE");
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
                case 5:
                    System.out.print("Digite a senha:");
                    SDG = captura.nextInt();
                    if (SDG == Senha5 || SDG == SDGM) {
                        System.out.println("Youtube");
                        java.awt.Desktop.getDesktop().browse(new java.net.URI(site5));
                        System.out.println("DESEJA ESCOLHER OUTRA OPÇÃO?");
                        System.out.println("SIM = 1");
                        System.out.println("NÃO = 2");
                        System.out.print("Digite:");
                        continuar = captura.nextInt();
                        if (continuar == 1) {
                        } else {
                            reiniciar = false;
                            System.out.println("============FIM============");
                        }
                    } else {
                        System.out.println("SENHA INCORETA");
                        System.out.println("DESEJA TENTAR NOVAMENTE");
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
                case 6:
                    System.out.print("Digite a senha:");
                    SDG = captura.nextInt();
                    if (SDG == Senha6 || SDG == SDGM) {
                        System.out.println("Discord");
                        java.awt.Desktop.getDesktop().browse(new java.net.URI(site6));
                        System.out.println("DESEJA ESCOLHER OUTRA OPÇÃO?");
                        System.out.println("SIM = 1");
                        System.out.println("NÃO = 2");
                        System.out.print("Digite:");
                        continuar = captura.nextInt();
                        if (continuar == 1) {
                        } else {
                            reiniciar = false;
                            System.out.println("============FIM============");
                        }
                    } else {
                        System.out.println("SENHA INCORETA");
                        System.out.println("DESEJA TENTAR NOVAMENTE");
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
                case 7:
                    System.out.print("Digite a senha:");
                    SDG = captura.nextInt();
                    if (SDG == Senha7 || SDG == SDGM) {
                        System.out.println("Xbox");
                        java.awt.Desktop.getDesktop().browse(new java.net.URI(site7));
                        System.out.println("DESEJA ESCOLHER OUTRA OPÇÃO?");
                        System.out.println("SIM = 1");
                        System.out.println("NÃO = 2");
                        System.out.print("Digite:");
                        continuar = captura.nextInt();
                        if (continuar == 1) {
                        } else {
                            reiniciar = false;
                            System.out.println("============FIM============");
                        }
                    } else {
                        System.out.println("SENHA INCORETA");
                        System.out.println("DESEJA TENTAR NOVAMENTE");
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
                case 8:
                    System.out.print("Digite a senha:");
                    SDG = captura.nextInt();
                    if (SDG == Senha8 || SDG == SDGM) {
                        System.out.println("Mms Cards");
                        java.awt.Desktop.getDesktop().browse(new java.net.URI(site8));
                        System.out.println("DESEJA ESCOLHER OUTRA OPÇÃO?");
                        System.out.println("SIM = 1");
                        System.out.println("NÃO = 2");
                        System.out.print("Digite:");
                        continuar = captura.nextInt();
                        if (continuar == 1) {
                        } else {
                            reiniciar = false;
                            System.out.println("============FIM============");
                        }
                    } else {
                        System.out.println("SENHA INCORETA");
                        System.out.println("DESEJA TENTAR NOVAMENTE");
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
                case 9:
                    System.out.print("Digite a senha:");
                    SDG = captura.nextInt();
                    if (SDG == Senha9 || SDG == SDGM) {
                        System.out.println("Microsoft");
                        java.awt.Desktop.getDesktop().browse(new java.net.URI(site9));
                        System.out.println("DESEJA ESCOLHER OUTRA OPÇÃO?");
                        System.out.println("SIM = 1");
                        System.out.println("NÃO = 2");
                        System.out.print("Digite:");
                        continuar = captura.nextInt();
                        if (continuar == 1) {
                        } else {
                            reiniciar = false;
                            System.out.println("============FIM============");
                        }
                    } else {
                        System.out.println("SENHA INCORETA");
                        System.out.println("DESEJA TENTAR NOVAMENTE");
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
                case 10:
                    System.out.print("Digite a senha:");
                    SDG = captura.nextInt();
                    if (SDG == Senha10 || SDG == SDGM) {
                        System.out.println("Steam");
                        java.awt.Desktop.getDesktop().browse(new java.net.URI(site10));
                        System.out.println("DESEJA ESCOLHER OUTRA OPÇÃO?");
                        System.out.println("SIM = 1");
                        System.out.println("NÃO = 2");
                        System.out.print("Digite:");
                        continuar = captura.nextInt();
                        if (continuar == 1) {
                        } else {
                            reiniciar = false;
                            System.out.println("============FIM============");
                        }
                    } else {
                        System.out.println("SENHA INCORETA");
                        System.out.println("DESEJA TENTAR NOVAMENTE");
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
                    System.out.println("SITE NÃO ENCONTRADO");
                    System.out.println("DESEJA ESCOLHER OUTRA OPÇÃO?");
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
                    break;

            }//fim do case

        }//fim do while

    }//fim do main

}//fim da classe
