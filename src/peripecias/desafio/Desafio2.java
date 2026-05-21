package peripecias.desafio;

import java.util.Scanner;
import java.io.File;

/**
 * Desafio 2: 
 * Acesso à Pasta com Senha 
 * Escreva um programa em Java que solicite
 * ao usuário uma senha para acessar uma pasta previamente criada. 
 * Se a senha fornecida pelo usuário estiver correta, o programa deverá exibir o conteúdo
 * da pasta; 
 * caso contrário, deve exibir uma mensagem de erro. 
 * Detalhe: 
 * 1.Defina uma senha fixa no programa. 
 * 2. Solicite ao usuário que digite a senha. 
 * 3. Compare a senha digitada com a senha fixa. 
 * 4. Se as senhas coincidirem, liste o conteúdo da pasta; 
 * caso contrário, exiba uma mensagem de erro.
 */
public class Desafio2 {

    public static void main(String[] args) {
        desafio2();
    }
    
    
    public static void desafio2() {

         System.out.println("\n************ DESAFIO 2 **************");
        Scanner scanner = new Scanner(System.in);

        //.Defina uma senha fixa no programa. 
        String senhaSisema = "123";

        //2. Solicite ao usuário que digite a senha.
        System.out.print("Porfavor , digite a senha para acessar: ");
        String senhaDigitada = scanner.next();

        //3. Compare a senha digitada com a senha fixa. 
        if (senhaDigitada.equals(senhaSisema)) {

            // 4. Se as senhas coincidirem, liste o conteúdo da pasta;
            String caminhoPasta = "C:\\Users\\Usuario\\Desktop\\Desafio";
            File pasta = new File(caminhoPasta);

            File[] arquivos = pasta.listFiles(); // usando listFiles da classe nativa Files
            System.out.println("Conteudo da pasta solicitada " + caminhoPasta);
            for (File arquivo : arquivos) {
                System.out.println(arquivo.getName());
            }
        } else // caso contrário, exiba uma mensagem de erro.
        {
            System.out.println("SENHA INCORRETA !!!!");
        }
    }
}
