package evoolua_if_else;

/**
 * @author Evolua Turma 6 - If
 */
public class If_Simples {

    public static void main(String[] args) {

        /* Victor abre Auto Escola -> TeteuAuto Escola
           
        Regra do seu negocio - condicao para CNH
           Se a pessoa tiver mais que 18 anos -> pode tirar CNH
           Se tiver menos que 18 anos -> não pode tirar CNH
           Se tiver 18 anos tambem pode tirar CNH
         */
 /* estrutura Padrao do IF
        if (condição for verdadeira {
             Faz tal coisa
        }
         */
        String nome = "Thiagovisk"; // nome da Pessoa que vai na AutoEscola Teteu
        int idadePessoa = 18; // idade da pessoa
        int idadeMinima = 18; // idade minima para tirar CNH

        /* 01 - Se a Pessoa que chegar na AutoEscola tiver mais que 18 anos*/
        if (idadePessoa > idadeMinima) {
            System.out.println("pode tirar CNH " + nome);
        }

        /* 02 - Se a Pessoa que chegar na AutoEscola tiver 18 anos , pode tirar CNH*/
        if (idadePessoa == idadeMinima) {
            System.out.println("pode tirar CNH " + nome);
        }

        /* 03 - Se a Pessoa que chegar na AutoEscola tiver menos que 18 anos*/
        if (idadePessoa < idadeMinima) {
            System.out.println("nao pode tirar CNH " + nome);
        }

    }

    // condição foto Tetra Teta
    /*
    Se vc mostrar pro pai => vai chamar de Gay
    Se voce mostrar pra mae -> vai te bater
    Se voce mostrar pro Teteu -> Vai querer roubar
    
    Habilitação tem que ser maior que 18
    Se voce tiver menos que 18 anos -> vc nao pode tirar a habilitacao
    Se voce tiver mais que 18 anos -> vc pode tirar CNH
    
    
     */
}
