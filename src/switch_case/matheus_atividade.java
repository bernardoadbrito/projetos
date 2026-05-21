
package switch_case;

import java.util.Scanner;

/**
 *
 * @author Matheus
 */
public class matheus_atividade {public static void main(String[] args) {

        int pedido; // variavel que vai receber o pedido , qual lanche

        System.out.println("========== Barraca de Lanches ==========");
        System.out.println("Menu de lanches: ");
        System.out.println("1 - X-Marmita");
        System.out.println("2 - X-Tudo Duplo");
        System.out.println("3 - X-Tudo Triplo");
        System.out.println("4 - X-Tudo Quadruplo");
        System.out.println("5 - Tripulo x");
        System.out.println("6 - x beicom");
        System.out.println("7 - xXx tudo");
        System.out.println("8 - x Pernio");
        System.out.println("9 - x costela");
        System.out.println("10 - x picanha");
        // scanner para receber as informações no Console
        Scanner capturaPedido = new Scanner(System.in);
        System.out.println("Digite o Pedido: ");
        pedido = capturaPedido.nextInt();

        // iremos o usar o Switch Case para determinar um caso , parecido com if
        /*
        CASO DIGITE 1 = VAI RECEBER A INFORMACAO 1
        CASO ....
         */
        switch (pedido) {
            // caso 1
            case 1:
                System.out.println("Voce escolheu:  X-Marmita");
                System.out.println("O preço é R$ 35,00");
                break;
            case 2:
                System.out.println("Voce escolheu:  X-Tudo Duplo");
                System.out.println("O preço é R$ 32,00");
                break;
            case 3:
                System.out.println("Voce escolheu:  X-Tudo Triplo");
                System.out.println("O preço é R$ 48,00");
                break;
            case 4:
                System.out.println("Voce escolheu:  X-Tudo Quadruplo");
                System.out.println("O preço é R$ 55,00");
                break;
            case 5:
                System.out.println("Voce escolheu: Tripulo x");
                System.out.println("O preço é R$ 40,00");
                break;
            case 6:
                System.out.println("Voce escolheu: x beicom");
                System.out.println("O preço é R$ 15,00");
                break;
            case 7:
                System.out.println("Voce escolheu: xXx tudo");
                System.out.println("O preço é R$ 60");
                break;
            case 8:
                System.out.println("Voce escolheu: x Pernio");
                System.out.println("O preço é R$ 10,00");
                break;
            case 9:
                System.out.println("Voce escolheu: x costela");
                System.out.println("O preço é R$ 10,00");
                break;
            case 10:
                System.out.println("Voce escolheu: x picanha");
                System.out.println("O preço é R$ 20,00");
                
            // caso nao fosse nenhum dos acima
            default:
                System.out.println("Erro: Voce escolheu um lacnhe que nao tenho !");
                break;
            //throw new AssertionError();
        }

    }
}