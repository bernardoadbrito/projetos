package peripecias.desafio;

import java.io.File; //2. Crie a pasta usando a classe `File`. | 4. Utilize a classe `File` novamente para criar o arquivo dentro da pasta especificada.
import java.io.IOException;
import java.util.Scanner;

/**
 * Desafio 1: Criar uma Pasta e um Arquivo Escreva um programa em Java que
 * solicite ao usuário o nome de uma pasta a ser criada. Após criar a pasta, o
 * programa deve criar um arquivo dentro dessa pasta com um nome especificado
 * pelo usuário. Detalhe: 1. Solicite ao usuário o nome da pasta a ser criada.
 * 2. Crie a pasta usando a classe `File`. 3. Solicite ao usuário o nome do
 * arquivo a ser criado dentro da pasta. 4. Utilize a classe `File` novamente
 * para criar o arquivo dentro da pasta especificada.
 */
public class Desafio1 {

    public static void main(String[] args) {
        
        System.out.println("\n************ DESAFIO 1 **************");
        Scanner scanner = new Scanner(System.in);

        String rotaPasta = "C:\\Users\\Usuario\\Desktop\\Desafio";
        String path = rotaPasta;
        File diretorioPadrao = new File(path);

        //1. Solicite ao usuário o nome da pasta a ser criada.
        System.out.print("Digite o nome da pasta a ser criada: ");
        String nomePasta = scanner.nextLine();

        // Caminho completo da pasta a ser criada
        File pasta = new File(diretorioPadrao + "/" + nomePasta);
        if (!pasta.exists()) {
            pasta.mkdir();  // Criar a pasta
            System.out.println("Pasta criada em: " + pasta.getAbsolutePath());
        } else {
            System.out.println("A pasta já existe em: " + pasta.getAbsolutePath());
        }

        // 3. Solicite ao usuário o nome do arquivo a ser criado dentro da pasta.
        System.out.print("Digite o nome do arquivo a ser criado dentro da pasta: ");
        String nomeArquivo = scanner.nextLine();

        // Criar o arquivo dentro da pasta
        File arquivo = new File(pasta, nomeArquivo);
        try {
            if (arquivo.createNewFile()) {
                System.out.println("Arquivo criado em: " + arquivo.getAbsolutePath());
            } else {
                System.out.println("O arquivo já existe em: " + arquivo.getAbsolutePath());
            }
        } catch (IOException e) {
            System.out.println("Erro ao criar o arquivo: " + e.getMessage());
        }

        scanner.close();
        //Desafio2.desafio2();

    }
   
}
