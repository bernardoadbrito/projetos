package orientacaoObjeto;

/**
 * Carro: Motor, Portas, Porta malas, Direção, Banco Moto: Motor,partida, Porta
 * Malas
 *
 */
public class Main_tst4 {

    public static void main(String[] args) {
        Carro();
        System.out.println("=================================");
        Moto();
    }

    public static void Carro() {
        String Motor="V8";
        String Portas="4 Portas";
        String Porta_malas="60 Litros";
        String Direção="Volante";
        String Banco="4 Bancos";
        System.out.println(">Carro<");
        System.out.println("Motor: " + Motor);
        System.out.println("Portas: "+Portas);
        System.out.println("Porta malas: "+Porta_malas);
        System.out.println("Direção: "+Direção);
        System.out.println("Bancos: "+Banco);

    }
    public static void Moto() {
        System.out.println(">Moto<");
        String Motor="100cc",partida="Eletrica", Porta_Malas="2 Litros";
        System.out.println("Motor: "+Motor);
        System.out.println("Partida: "+partida);
        System.out.println("Porta Malas: "+Porta_Malas);
        
        
        
        
    }
}
