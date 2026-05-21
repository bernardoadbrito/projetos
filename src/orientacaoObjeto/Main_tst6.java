package orientacaoObjeto;

/**
 * Gato:     Patas, Cor, Raça, nome 
 * Cachorro: Patas, Cor, Raça, nome
 */
public class Main_tst6 {

    public static void main(String[] args) {
        Gato();
        System.out.println("==================");
        Cachorro();
    }
    public static void Gato() {
        String Patas="4 Patas", Cor="Azul", Raça="Vira lata", nome="Almondega";
        System.out.println(">Gato<");
        System.out.println("Patas: "+Patas);
        System.out.println("Cor: "+Cor);
        System.out.println("Raça: "+Raça);
        System.out.println("Nome: "+nome);
        
        
    }
    public static void Cachorro() {
        String Patas="4 Patas", Cor="Laranja", Raça="Pug", nome="Bolinha";
        System.out.println(">Cachorro<");
        System.out.println("Patas: "+Patas);
        System.out.println("Cor: "+Cor);
        System.out.println("Raça: "+Raça);
        System.out.println("Nome: "+nome);
    }
}
