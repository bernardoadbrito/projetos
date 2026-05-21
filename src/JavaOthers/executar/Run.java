package JavaOthers.executar;

import JavaOthers.calculo.Dividir;
import JavaOthers.calculo.Multiplicar;
//import JavaOthers.calculo.Somar;
import JavaOthers.calculo.Subtrair;

//import JavaOthers.calculo.*;
public class Run {

    public static void main(String[] args) {
        /*
        Somar s = new Somar();
        s.calculo();
         */
        Dividir d = new Dividir();
        d.calculo();

        Subtrair sub = new Subtrair();
        sub.calculo();

        Multiplicar m = new Multiplicar();
        m.calculo();

    }
}
