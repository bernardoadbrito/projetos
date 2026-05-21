package peripecias;

import java.io.IOException;

public class MainZao {

    public static void main(String[] args) throws IOException {
        System.out.println("*****************************");
        String pasta = "C:\\Users\\Usuario";
        Ler_diretorio_passando_Argumento.listarConteudoDiretorio(pasta);
        System.out.println("*****************************");
        System.out.println("*****************************");
        Ler_diretorio.listarConteudoDiretorio();
        System.out.println("*****************************");

    }

}
