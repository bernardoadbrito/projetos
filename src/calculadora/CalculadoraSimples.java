package calculadora;

/**
 * Calculaoora simples 11-02-2023
 */
public class CalculadoraSimples {

    public static void main(String[] args) {

        System.out.println("Soma: " + 1 + 2 + 3 + 4 + 5 + 6 + 7 + 8 + 9);
        System.out.println(1 + 2 + 3 + 4 + 5 + 6 + 7 + 8 + 9);
        System.out.println("Soma: " + (1 + 2 + 3 + 4 + 5 + 6 + 7 + 8 + 9));

        // resultado 1010 pois estou concatenando os dados      
        System.out.println("Soma: " + 10 + 10);

        // Soma: 10 + 10 = 20
        System.out.println("Soma: " + (10 + 10));

        // Subtrair: 20 - 10 = 10 
        System.out.println("Subtração: " + (20 - 10));

        // Multiplicar:  7 * 7 = 49
        System.out.println("Multiplicação: " + (7 * 7));

        // Digidir: 10 / 2 = 5
        System.out.println("Divisão: " + (10 / 2));

    }

}
