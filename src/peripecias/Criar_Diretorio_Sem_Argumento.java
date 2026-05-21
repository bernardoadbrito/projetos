package peripecias;

import java.io.*;// biblioteca importada

public class Criar_Diretorio_Sem_Argumento {

    /* criarndo o metodo */
    public static void criarDiretorioSemArgumento() {
        File criarDiretorio = new File("c:\\anninnhha2\\");
        criarDiretorio.mkdir();
    }


    /* Main para executar */
    public static void main(String[] args) throws IOException {
        //criarDiretorioSemArgumento(); // chamando o diretorio

    }

}
          