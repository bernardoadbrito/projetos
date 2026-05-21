package abrindoSite;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.Scanner;

public class AbrindoSite_digitandoSenha_externa {

    public static void main(String[] args)
            throws URISyntaxException, IOException {

        String senha = "1234"; // senha do Sistema par abrir
        String senhaDigita;
        String site = "www.terra.com.br";

        /* para capturar a senha digitada pelo Console*/
        Scanner capturaSenha = new Scanner(System.in);
        System.out.println("Digite a senha: ");
        senhaDigita = capturaSenha.next();

        if (senha.equals(senhaDigita)) {
            System.out.println("Abrindo site - senha ok -> " + site);
            java.awt.Desktop.getDesktop().browse(new java.net.URI(site));
        } else {
            System.out.println("Voce digitou a senha errada sua Mumia !");
        }

    }

}
