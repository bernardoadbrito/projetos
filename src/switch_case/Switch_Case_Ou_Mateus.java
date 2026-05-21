package switch_case;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.Scanner;

/**
 *
 * @author Mateus 13/05/2023
 */
public class Switch_Case_Ou_Mateus {

    public static void main(String[] args) throws URISyntaxException, IOException {
        int operacao = -1;
        int continuar;
        boolean reiniciar = true;

        int site;
        int SDG;
        int SDGM = 1234;
        int Senha1 = 12;
        int Senha2 = 654;
        int Senha3 = 234;
        int Senha4 = 8070;
        int Senha5 = 1030;
        int Senha6 = 3090;
        int Senha7 = 1020;
        int Senha8 = 3060;
        int Senha9 = 4090;
        int Senha10 = 4080;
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

        //while (reiniciar) {
        while (reiniciar == true) {
            System.out.println("================MENU SITE==================");
            System.out.println("1 - Ruler 34");
            System.out.println("2 - Krunker");
            System.out.println("3 - Monte seu pc");
            System.out.println("4 - Caixa");
            System.out.println("5 - Universo");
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
                    System.out.print("Digite a senha: ");
                    SDG = captura.nextInt();

                    if (SDG == Senha1 || SDG == SDGM) {
                        System.out.println("ruler 34");
                        java.awt.Desktop.getDesktop().browse(new java.net.URI(site1));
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
                    System.out.print("Digite a senha: ");
                    SDG = captura.nextInt();

                    if (SDG == Senha2 || SDG == SDGM) {
                        System.out.println("ruler 34");
                        java.awt.Desktop.getDesktop().browse(new java.net.URI(site2));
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
                    System.out.print("Digite a senha: ");
                    SDG = captura.nextInt();

                    if (SDG == Senha3 || SDG == SDGM) {
                        System.out.println("ruler 34");
                        java.awt.Desktop.getDesktop().browse(new java.net.URI(site3));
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

                case 4:
                    System.out.print("Digite a senha: ");
                    SDG = captura.nextInt();

                    if (SDG == Senha4 || SDG == SDGM) {
                        System.out.println("ruler 34");
                        java.awt.Desktop.getDesktop().browse(new java.net.URI(site4));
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
                case 5:
                    System.out.print("Digite a senha: ");
                    SDG = captura.nextInt();

                    if (SDG == Senha5 || SDG == SDGM) {
                        System.out.println("ruler 34");
                        java.awt.Desktop.getDesktop().browse(new java.net.URI(site5));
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
                case 6:
                    System.out.print("Digite a senha: ");
                    SDG = captura.nextInt();

                    if (SDG == Senha6 || SDG == SDGM) {
                        System.out.println("ruler 34");
                        java.awt.Desktop.getDesktop().browse(new java.net.URI(site6));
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
                case 7:
                    System.out.print("Digite a senha: ");
                    SDG = captura.nextInt();

                    if (SDG == Senha7 || SDG == SDGM) {
                        System.out.println("ruler 34");
                        java.awt.Desktop.getDesktop().browse(new java.net.URI(site7));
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
                case 8:
                    System.out.print("Digite a senha: ");
                    SDG = captura.nextInt();

                    if (SDG == Senha8 || SDG == SDGM) {
                        System.out.println("ruler 34");
                        java.awt.Desktop.getDesktop().browse(new java.net.URI(site8));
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
                case 9:
                    System.out.print("Digite a senha: ");
                    SDG = captura.nextInt();

                    if (SDG == Senha9 || SDG == SDGM) {
                        System.out.println("ruler 34");
                        java.awt.Desktop.getDesktop().browse(new java.net.URI(site9));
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
                case 10:
                    System.out.print("Digite a senha: ");
                    SDG = captura.nextInt();

                    if (SDG == Senha10 || SDG == SDGM) {
                        System.out.println("ruler 34");
                        java.awt.Desktop.getDesktop().browse(new java.net.URI(site10));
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
                    System.out.println();
                    System.out.println("Opaaaaaa Opção Invalida !!!");
                    System.out.println("Saindoooooooooo ");
                    reiniciar = false;
            }
        }
    }
}
