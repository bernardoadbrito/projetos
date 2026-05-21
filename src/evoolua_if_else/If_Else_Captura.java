package evoolua_if_else;

// Biblioteca de Utilitarios do Java - estamos usando o Scanner
import java.util.Scanner;

public class If_Else_Captura {

    /**
     * Metodo Main
     */
    public static void main(String[] args) {

        /**
         * Passar dois nmeros e saber qual é maior
         */

        // Iniciando nosso Scanner para receber os dados que passaremos 
        Scanner captura = new Scanner(System.in);
        int primeiroNumero; // decalarando a variavel Primeiro Numero
        int segundoNumero;  // decalarando a variavel Segundo  Numero

        // recebendo o primeiro numero
        System.out.println("Digite o primeiro numero: ");
        primeiroNumero = captura.nextInt();

        // recebendo o segundo numero
        System.out.println("Digite o segundo numero: ");
        segundoNumero = captura.nextInt();

        
        // Se Primeiro numero for maior que Segundo numero
        if (primeiroNumero > segundoNumero) 
        {
            System.out.println("Primeiro numero maior = " + primeiroNumero);
        } 
        
        // Se Segundo numero for maior que Primeiro numero
        else if (segundoNumero > primeiroNumero)
        {
            System.out.println("Segundo numero maior = " + segundoNumero);
        }
        
        // senao , sao  iguais
        else
        {
            System.out.println("Numeros sao Iguais... " + primeiroNumero);    
        }

    }

}
