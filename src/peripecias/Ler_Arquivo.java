package peripecias;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Ler_Arquivo {

    public static void main(String[] args) {

        //criando variavel para nossa rota do arquivo
        String path = "C:\\teste\\";

        //criando variavel para receber nosso arquivo txt
        String arquivo = "ler.txt"; //arquivo txt

        System.out.println("*********************************");
        System.out.println("******** LENDO ARQUIVO TXT ******");
        System.out.println("Arquivo: " + path + arquivo);
        System.out.println("*********************************");

        File file = new File(path + arquivo);

        Scanner lendo = null;
        //criamos tryCath para tratar caso algo dê errado
        try {
            lendo = new Scanner(file);
            // while para percorrer nosso arquivo
            while (lendo.hasNextLine()) {
                System.out.println(lendo.nextLine());
            }
        } //excessão
        catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        } //finalizando processo
        finally {
            if (lendo != null) {
                lendo.close();
            }
        }
    }
}
