package orientacaoObjeto;

/**
 * Computador:Placa Video, Processador, memoria, fonte 
 * Notebook:  Placa Video,Processador, memoria, fonte, Tela 
 * Monitor:   Hertz, Tela, Botoes, Conexao
 */
public class Main_tst3 {

    public static void main(String[] args) {

    }// fim main
    
    public static void computador(String modeloPlacaVideo, String tipoProcessador, String qtdeMemoria, String capacidadeFonte){
        System.out.println("COMPUTADOR");
        System.out.println("Modelo da Placa de Video: " + modeloPlacaVideo);
        System.out.println("Tipo de Processador: " + tipoProcessador);
        System.out.println("Quantidade de Memoria: " + qtdeMemoria);
        System.out.println("Capacidade da Fonte: " + capacidadeFonte);
    }// fim do metodo
    
    public static void notebook(String modeloPlacaVideo, String tipoProcessador, String qtdeMemoria, String capacidadeFonte, String  tipoTela){
        System.out.println("NOTEBOOK");
        System.out.println("Modelo da Placa de Video: " + modeloPlacaVideo);
        System.out.println("Tipo de Processador: " + tipoProcessador);
        System.out.println("Quantidade de Memoria: " + qtdeMemoria);
        System.out.println("Capacidade da Fonte: " + capacidadeFonte);
        System.out.println("Tipo de Tela: " + tipoTela);
    }// fim do metodo
    
    public static void monitor(String hertz, String TipoTela, String qtdeBotoes, String tipoConexao){
        System.out.println("MONITOR");
        System.out.println("Qtde Hertz: " + hertz);
        System.out.println("Tipo de Tela: " + TipoTela);
        System.out.println("Quantidade de Botoes: " + qtdeBotoes);
        System.out.println("Tipo de Conexão: " + tipoConexao);
    }// fim do metodo

}// fim da classe
