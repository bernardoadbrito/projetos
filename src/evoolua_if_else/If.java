package evoolua_if_else;
/*
CONDIÇÃO = TOMADA DE DECISAO
*/
public class If {
    
    public static void main(String[] args) {
        System.out.println("******* Condicao IF Simples *******");
        /*
        if "se" ("condicao bolleana ou verdade" ) { "ação"}
        */
        
        /** IF Simples - sem parametros*/
        /*if (true) {
            System.out.println("ok");
        }*/
     
        /** TOMADA DE DECISAO , Se pode dar entrada na CNH */
        int idadePessoa = 18;
        
        /* se a idade é maior que 18*/
        /*if (idadePessoa > 18) {
            System.out.println("Pode dar entrada na Habilitacao !");
            System.out.println("Idade = " + idadePessoa);
        }*/

        /* se a idade é igual ou maior que 18*/
        /*if (idadePessoa >= 18) {
            System.out.println("Pode dar entrada na Habilitacao !");
            System.out.println("Idade = " + idadePessoa);
        }*/
        
        
        
        /** TOMADA DE DECISAO, se passou na prova onde a media é 5*/
        int notaAluno = 4;
        
        /* Se a nota do aluno é maior que 5*/
        /*if (notaAluno > 5) {
            System.out.println("Aluno aprovado , com a nota " + notaAluno);
        }*/
        
        /* Se a nota do aluno é igual ou maior que 5*/
        if (notaAluno >= 5) {
            System.out.println("Aluno aprovado , com a nota " + notaAluno);
        }/* adicionando condicao para caso o Aluno tire nota menor que 5 */
        if (notaAluno < 5) {
            System.out.println("Aluno reprovado , com nota " + notaAluno);
        }
        
    }
}
