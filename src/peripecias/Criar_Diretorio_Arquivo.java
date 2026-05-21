package peripecias;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Criar_Diretorio_Arquivo {

    /* main - que executa */
    public static void main(String[] args) throws IOException {

        String criandoPasta = "c:\\javaSabado\\";
        /* criando a pasta*/
        File criarDiretorio = new File(criandoPasta);
        criarDiretorio.mkdir();

        /* definindo nome do arquivo */
        String nomeArquivoSerCriado = "meu_teste.txt";

        /* caminho pasta de onde sera criado o arquivo*/
        String localOndeArquivoEsta = "/javaSabado/";

        /* instanciando a rota com o nome do arquivo */
        File arquivo = new File(localOndeArquivoEsta + nomeArquivoSerCriado);
        /* criando o arquivo */
        FileWriter fw = new FileWriter(arquivo);

    }// fecha main
}
