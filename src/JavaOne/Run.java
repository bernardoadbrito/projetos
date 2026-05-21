package JavaOne;

/* classe de execucao */
public class Run {
    /* Main executar */
    public static void main(String[] args) {

        Somar c = new Somar();
        c.calculo();

        Subtrair s = new Subtrair();
        s.calculo();
    }// fecha Main
}// fecha classe de executar

/**************** demais classes *************************/
/***** Classe 1 ******************************************/
class Somar {
    public void calculo() {
        int a = 10;
        int b = 10;
        int resultado = a + b;
        System.out.println("Resultado: " + resultado);
    }// fecha calculo  
}// fecha tudo

/***** Classe 2 ******************************************/
class Subtrair {
    public void calculo() {
        int a = 10;
        int b = 5;
        int resultado = a - b;
        System.out.println("Resultado: " + resultado);
    }// fecha calculo
}// fecha subtrair
