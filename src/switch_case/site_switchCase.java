package switch_case;

import java.awt.*;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.Scanner;
import javax.swing.*;

public class site_switchCase {

    public static void main(String[] args)
            throws URISyntaxException, IOException {

        int site;

        // Menu para escolher qual site irá abrir
        System.out.println("============= MENU SITE =============");
        System.out.println("1 - Abrir Google");
        System.out.println("2 - Abrir Evolua");
        System.out.println("======================================");

        Scanner captura = new Scanner(System.in);
        System.out.print("Escolha sua opção: ");
        site = captura.nextInt();

        // estrutura da nossa tomada de decisao - CASE
        switch (site) {
            case 1:
                System.out.println("Voce está abrindo a opção 1 - Google");
                String site1 = "https://google.com.br";
                java.awt.Desktop.getDesktop().browse(new java.net.URI(site1));
                break;
            case 2:
                System.out.println("Voce está abrindo a opção 2 - Evolua");
                String site2 = "https://evoluasumare.com.br";
                java.awt.Desktop.getDesktop().browse(new java.net.URI(site2));
                break;
            default:
                JOptionPane.showMessageDialog(null, "Voce não escolheu nenhuma opção valida !","ALERTA !!!", JOptionPane.WARNING_MESSAGE);
                System.out.println("Voce não escolheu nenhuma opção valida !");
                break;

        }// fecha switch case

    }//fecha main

}// fecha classe
