package orientacaoObjeto;

/*
Exemplo 01
Cadeira	: Grande,Velha,Madeira, Ferro, Pernas
Mesa	: Grande,Velha,Madeira, Ferro, Pernas, Cadeira 
 */
public class Main_tst2 {

    /* Metodo Main */
    public static void main(String[] args) {

        cadeira("Grande", "Velho", "Ferro", "4 pernas");
        cadeira("Pequeno", "Novo", "Madeira", "4 pernas");
        mesa("Media", "Nova", "Vidro", "4 pernas", "4 cadeiras");

    }// fim main

    /* Metodo: criando cadeira */
    public static void cadeira(String tamanho, String estadoDeConservacao, String material, String qtdePernas) {
        System.out.println("CADEIRA");

        //String tamanho = "Grande";
        System.out.println("Tamanho: " + tamanho);

        //String estadoDeConservacao = "Velha";
        System.out.println("Estado de Conservação : " + estadoDeConservacao);

        //String material = "madeira";
        System.out.println("Material: " + material);

        //String qtdePernas = "4 pernas";
        System.out.println("Quantidade de Pernas: " + qtdePernas);
    }//fim do metodo

    /* Metodo: criando mesa */
    public static void mesa(String tamanho, String estadoDeConservacao, String material, String qtdePernas, String adicional) {
        System.out.println("MESA");

        //String tamanho = "Grande";
        System.out.println("Tamanho: " + tamanho);

        //String estadoDeConservacao = "Velha";
        System.out.println("Estado de Conservação : " + estadoDeConservacao);

        //String material = "madeira";
        System.out.println("Material: " + material);

        //String qtdePernas = "4 pernas";
        System.out.println("Quantidade de Pernas: " + qtdePernas);

        //String adicional = "Cadeira";
        System.out.println("Adicional: " + adicional);
    }//fim do metodo

}// fim da classe
