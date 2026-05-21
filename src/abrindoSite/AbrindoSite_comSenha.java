
package abrindoSite;

import java.io.IOException;
import java.net.URISyntaxException;

public class AbrindoSite_comSenha {

    public static void main(String[] args)
            throws URISyntaxException, IOException {

        String senha = "1234";
        String site = "https://evoluasumare.com.br";
   
        if (senha.equals("1234")) {
        System.out.println("Abrindo site - senha ok -> " + site);
        java.awt.Desktop.getDesktop().browse(new java.net.URI(site));            
        }else{
            System.out.println("Voce digitou a senha errada sua Mumia !");
        }
    
    
    }
    
}

