package switch_case;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.Scanner;

/**
 * Desafio: Baseado no codigo do Matheus que criou o while , quando digita a
 senha errada ele reinicia Agora como desafio , caso acerte a senha , o site
 vai abrir OK dai coloque no Menu a opção se deseja continuar ou sair Se
 continuar , vai reiniciar a aplicacao Se sair, encerre a aplicacao
 */
public class while_Desafio_Matheus {

    public static void main(String[] args) throws URISyntaxException, IOException {
        /* PARA REINICIAR COM O WHILE SEM PRECISAR FICAR EXECUTANDO - LOOP*/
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
                    System.out.print("Digite a senha:");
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

                        }
                        if (continuar == 2) {
                            reiniciar = false;
                            System.out.println("Novo:");
                        } else {
                            System.out.println("Senha errada");
                            reiniciar = true;

                        }
                    }
                    break;
                case 2:
                    System.out.print("Digite a senha:");
                    SDG = captura.nextInt();
                    if (SDG == Senha2) {
                        System.out.println("Krunker");
                        java.awt.Desktop.getDesktop().browse(new java.net.URI(site2));
                        System.out.println("Deseja continuar?");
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
                        System.out.print("Senha Mestre:");
                        SDG = captura.nextInt();
                        if (SDG == SDGM) {
                            System.out.println("Krunker");
                            java.awt.Desktop.getDesktop().browse(new java.net.URI(site2));
                            System.out.println("Deseja continuar?");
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
                            System.out.println("SENHA ERRADA");
                            System.out.println("============================================");
                            System.out.println("Reiniciando...");
                            System.out.println("============================================");
                            reiniciar = true; // falso para reiniciar a aplicacao
                        }
                    }
                    break;
                case 3:
                    System.out.print("Digite a senha:");
                    SDG = captura.nextInt();
                    if (SDG == Senha3) {
                        System.out.println(" Monte seu pc");
                        java.awt.Desktop.getDesktop().browse(new java.net.URI(site3));
                        System.out.println("Deseja continuar?");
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
                        System.out.print("Senha Mestre:");
                        SDG = captura.nextInt();
                        if (SDG == SDGM) {
                            System.out.println(" Monte seu pc");
                            java.awt.Desktop.getDesktop().browse(new java.net.URI(site3));
                            System.out.println("Deseja continuar?");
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
                            System.out.println("SENHA ERRADA");
                            System.out.println("============================================");
                            System.out.println("Reiniciando...");
                            System.out.println("============================================");
                            reiniciar = true;
                        }
                    }
                    break;
                case 4:
                    System.out.print("Digite a senha:");
                    SDG = captura.nextInt();
                    if (SDG == Senha4) {
                        System.out.println("Caixa");
                        java.awt.Desktop.getDesktop().browse(new java.net.URI(site4));
                        System.out.println("Deseja continuar?");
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
                        System.out.print("Senha Mestre:");
                        SDG = captura.nextInt();
                        if (SDG == SDGM) {
                            System.out.println("Caixa");
                            java.awt.Desktop.getDesktop().browse(new java.net.URI(site4));
                            System.out.println("Deseja continuar?");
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
                            System.out.println("SENHA ERRADA");
                            System.out.println("============================================");
                            System.out.println("Reiniciando...");
                            System.out.println("============================================");
                            reiniciar = true;
                        }
                    }
                    break;
                case 5:
                    System.out.print("Digite a senha:");
                    SDG = captura.nextInt();
                    if (SDG == Senha5) {
                        System.out.println("Universo");
                        java.awt.Desktop.getDesktop().browse(new java.net.URI(site5));
                        System.out.println("Deseja continuar?");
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
                        System.out.print("Senha Mestre:");
                        SDG = captura.nextInt();
                        if (SDG == SDGM) {
                            System.out.println("Universo");
                            java.awt.Desktop.getDesktop().browse(new java.net.URI(site5));
                            System.out.println("Deseja continuar?");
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
                            System.out.println("SENHA ERRADA");
                            System.out.println("============================================");
                            System.out.println("Reiniciando...");
                            System.out.println("============================================");
                            reiniciar = true;
                        }
                    }
                    break;
                case 6:
                    System.out.print("Digite a senha:");
                    SDG = captura.nextInt();
                    if (SDG == Senha6) {
                        System.out.println("Zoom");
                        java.awt.Desktop.getDesktop().browse(new java.net.URI(site6));
                        System.out.println("Deseja continuar?");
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
                        System.out.print("Senha Mestre:");
                        SDG = captura.nextInt();
                        if (SDG == SDGM) {
                            System.out.println("Zoom");
                            java.awt.Desktop.getDesktop().browse(new java.net.URI(site6));
                            System.out.println("Deseja continuar?");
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
                            System.out.println("SENHA ERRADA");
                            System.out.println("============================================");
                            System.out.println("Reiniciando...");
                            System.out.println("============================================");
                            reiniciar = true;
                        }
                    }
                    break;
                case 7:
                    System.out.print("Digite a senha:");
                    SDG = captura.nextInt();
                    if (SDG == Senha7) {
                        System.out.println("Lnha");
                        java.awt.Desktop.getDesktop().browse(new java.net.URI(site7));
                        System.out.println("Deseja continuar?");
                        System.out.println("SIM = 1");
                        System.out.println("NÃO = 2");
                        System.out.print("Digite:");
                        continuar = captura.nextInt();
                        if (continuar == 1) {
                            reiniciar = true;

                        } else {
                            reiniciar = false;
                            System.out.println("============FIM============");
                        }// falso para encerrar a aplicacao
                    } else {
                        System.out.print("Senha Mestre:");
                        SDG = captura.nextInt();
                        if (SDG == SDGM) {
                            System.out.println("Linha");
                            java.awt.Desktop.getDesktop().browse(new java.net.URI(site7));
                            reiniciar = true;
                        } else {
                            System.out.println("SENHA ERRADA");
                            System.out.println("============================================");
                            System.out.println("Reiniciando...");
                            System.out.println("============================================");
                            reiniciar = true;
                        }
                    }
                    break;
                case 8:
                    System.out.print("Digite a senha:");
                    SDG = captura.nextInt();
                    if (SDG == Senha8) {
                        System.out.println("Evolua");
                        java.awt.Desktop.getDesktop().browse(new java.net.URI(site8));
                        System.out.println("Deseja continuar?");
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
                        System.out.print("Senha Mestre:");
                        SDG = captura.nextInt();
                        if (SDG == SDGM) {
                            System.out.println("Evolua");
                            java.awt.Desktop.getDesktop().browse(new java.net.URI(site8));
                            System.out.println("Deseja continuar?");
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
                            System.out.println("SENHA ERRADA");
                            System.out.println("============================================");
                            System.out.println("Reiniciando...");
                            System.out.println("============================================");
                            reiniciar = true;
                        }
                    }
                    break;
                case 9:
                    System.out.print("Digite a senha:");
                    SDG = captura.nextInt();
                    if (SDG == Senha9) {
                        System.out.println("Tatu");
                        java.awt.Desktop.getDesktop().browse(new java.net.URI(site9));
                        System.out.println("Deseja continuar?");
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
                        System.out.print("Senha Mestre:");
                        SDG = captura.nextInt();
                        if (SDG == SDGM) {
                            System.out.println("Tatu");
                            java.awt.Desktop.getDesktop().browse(new java.net.URI(site9));
                            System.out.println("Deseja continuar?");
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
                            System.out.println("SENHA ERRADA");
                            System.out.println("============================================");
                            System.out.println("Reiniciando...");
                            System.out.println("============================================");
                            reiniciar = true;
                        }
                    }
                    break;
                case 10:
                    System.out.print("Digite a senha:");
                    SDG = captura.nextInt();
                    if (SDG == Senha10) {
                        System.out.println("Mope");
                        java.awt.Desktop.getDesktop().browse(new java.net.URI(site10));
                        System.out.println("Deseja continuar?");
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
                        System.out.print("Senha Mestre:");
                        SDG = captura.nextInt();
                        if (SDG == SDGM) {
                            System.out.println("Mope");
                            java.awt.Desktop.getDesktop().browse(new java.net.URI(site10));
                            System.out.println("Deseja continuar?");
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
                            System.out.println("SENHA ERRADA");
                            System.out.println("============================================");
                            System.out.println("Reiniciando...");
                            System.out.println("============================================");
                            reiniciar = true;
                        }
                    }
                    break;

                default:
                    System.out.println("Deseja continuar?");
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

                    break;

            }

        }
    }
}
