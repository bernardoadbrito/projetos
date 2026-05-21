package peripecias;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Criar_Arquivo {

    public static void criarArquivo() throws IOException {

        /* definindo nome do arquivo para criar */
        String nomeArquivoSerCriado = "meu_teste2.txt";

        /* pasta de onde sera criado o arquivo*/
        String ondeEstaArquivo = "/javaSabado/";

        /* instanciando a rota com o nome do arquivo */
        File arquivo = new File(ondeEstaArquivo + nomeArquivoSerCriado);
        /* criando o arquivo */
        FileWriter fw = new FileWriter(arquivo);
        //new BufferedWriter(fw);

    }

    public static void main(String[] args) throws IOException {
        criarArquivo();
    }
}
