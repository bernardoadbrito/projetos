package peripecias;

import java.io.File;

public class Ler_diretorio_passando_Argumento {

    /* metodo que vai listar conteudo do meu diretorio */
    public static void listarConteudoDiretorio(String pasta) {
        System.out.println("******************************************");
        System.out.println("******************************************");
        System.out.println("*** Local: " + pasta + "  ***");
        System.out.println("******************************************");
        System.out.println("******************************************\n");
        /* instanciamos a rota do diretorio */
        File diretorio = new File(pasta);
        /* criamos uma lista */
        String lista[] = diretorio.list();
        /* percorrendo o diretorio e adicionando o conteudo */
        for (int conteudo = 0; conteudo < lista.length; conteudo++) {
            /* imprimindo o conteudo na tela*/
            System.out.println("******************************************");
            System.out.println("----> " + lista[conteudo]);
            System.out.println("******************************************");
        }
    }

    public static void main(String[] args) {
        String pasta = "C:\\Users\\Usuario\\Documents";
        listarConteudoDiretorio(pasta);
    }
}
