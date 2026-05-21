package orientacaoObjeto;

/**
 * Mateus:	Olhos, Tipo de Cabelo, Orelha, Boca, Sexo Victor:	Olhos, Tipo de
 * Cabelo, Orelha, Boca, Sexo
 */
public class Main_tst7 {

    public static void main(String[] args) {

        String nome = "Victor";
        String olhos = "lindos olhos de deus grego";
        String cabelo = "perfeito";
        String orelha = "normal";
        String boca = "sexy";
        String sexo = "macho graudo";
        Pessoa(nome, olhos, cabelo, orelha, boca, sexo);

        String nome1 = "Mateus";
        String olhos1 = "seqelado";
        String cabelo1 = "curto";
        String orelha1 = "dumbo";
        String boca1 = "sucsao_automatizada";
        String sexo1 = "mulhertromba";
        Pessoa(nome1, olhos1, cabelo1, orelha1, boca1, sexo1);

        Pessoa("Gabriel", "castanho", "curto", "Dumbo", "Royal", "masculino");

    }

    /*
    public static void mateus() {
        String olhos = "seqelado", cabelo = "curto", orelha = "dumbo", boca = "sucsao_automatizada", sexo = "mulhertromba";

        System.out.println("olhos: " + olhos);
        System.out.println("cabelo: " + cabelo);
        System.out.println("orelha" + orelha);
        System.out.println("boca" + boca);
        System.out.println("sexo" + sexo);

    }

    public static void victor() {
        String olhos = "lindos olhos de deus grego", cabelo = "perfeito", orelha = "normal", boca = "sexy", sexo = "macho graudo";

        System.out.println("olhos: " + olhos);
        System.out.println("cabelo: " + cabelo);
        System.out.println("orelha: " + orelha);
        System.out.println("boca: " + boca);
        System.out.println("sexo: " + sexo);

    }

    public static void Pessoa() {
        String nome = "Victor";
        String olhos = "lindos olhos de deus grego";
        String cabelo = "perfeito";
        String orelha = "normal";
        String boca = "sexy";
        String sexo = "macho graudo";

        System.out.println("Nome: " + nome);
        System.out.println("olhos: " + olhos);
        System.out.println("cabelo: " + cabelo);
        System.out.println("orelha: " + orelha);
        System.out.println("boca: " + boca);
        System.out.println("sexo: " + sexo);

    }    */
    public static void Pessoa(String nome, String olhos, String cabelo,
            String orelha, String boca, String sexo) {

        System.out.println("****************************");
        System.out.println("Nome: " + nome);
        System.out.println("olhos: " + olhos);
        System.out.println("cabelo: " + cabelo);
        System.out.println("orelha: " + orelha);
        System.out.println("boca: " + boca);
        System.out.println("sexo: " + sexo);

    }

}
