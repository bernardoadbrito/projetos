package calculadora;

/**
 * calculadora com variaveis 11-02-2023
 */
public class CalculadoraComVariaveis {

    public static void main(String[] args) {

        // criando variaveis para nosso calculo
        int valor1 = 10; // recebe valor1 que vamos informar aqui
        int valor2 = 10; // recebe valor2 que vamos informar aqui
        int valor3 = 1;
        
// criando variaveis para fazer o nosso calculo
        int soma = valor1 + valor2 + valor3;
        int subtrair = valor1 - valor2;
        int dividir = valor1 / valor2;
        int multiplicar = valor1 * valor2;
 
        // Somando
        System.out.println("Soma: " + soma);

        // Subtraindo
        System.out.println("Subtração: " + subtrair);

        //Dividindo
        System.out.println("Divisão: " + dividir);

        //multiplicando
        System.out.println("Multiplicação: " + multiplicar);

        /*
        // Somando
        System.out.println("Soma: " + (valor1 + valor2));

        // Subtraindo
        System.out.println("Subtração: " + (valor1 - valor2));

        //Dividindo
        System.out.println("Divisão: " + (valor1 / valor2));

        //multiplicando
        System.out.println("Multiplicação: " + (valor1 * valor2));
         */
    }

}
