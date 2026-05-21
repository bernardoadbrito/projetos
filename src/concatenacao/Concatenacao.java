package concatenacao;

public class Concatenacao {

    public static void main(String[] args) {
        /** imprimindo */
        System.out.println("Mateus com Agá Antonio da Silva");
        
        /** separando */
        System.out.print("Mateus ");
        System.out.print("com Agá ");
        System.out.print("Antonio ");
        System.out.println("da Silva ");

        /** Concatenando */
        System.out.println("Mateus " + "com Agá " + "Antonio " + "da Silva");
        
        String primeiroNome = "Victor ";
        String segundoNome = "com cê";
        String nome = primeiroNome + segundoNome;
        System.out.println(nome);
    }
}
