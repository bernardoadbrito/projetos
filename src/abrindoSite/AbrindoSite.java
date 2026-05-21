package abrindoSite;

import java.io.IOException;
import java.net.URISyntaxException;

public class AbrindoSite {

    public static void main(String[] args) throws URISyntaxException, IOException {
        String site = "https://uol.com.br";
        java.awt.Desktop.getDesktop().browse(new java.net.URI("https://ig.com.br"));
        java.awt.Desktop.getDesktop().browse(new java.net.URI(site));

    }
}
