 package evoolua_if_else;

public class If_Else_2 {

    public static void main(String[] args) {
        /**
         * TOMADA DE DECISAO, se passou na prova onde a media é 5
         */
        
        System.out.println("******* Condicao IF / Else *******");
        /*
        if "se" ("condicao bolleana ou verdade" ) { "ação"} senão ("outra ação")
        */
        
        
        int notaAluno = 5;

        /* Se a nota do aluno é igual ou maior que 5*/
        if (notaAluno >= 5) {
            System.out.println("Aluno aprovado , com a nota " + notaAluno);
        }
        else {
            System.out.println("Aluno reprovado , com nota " + notaAluno);
        }
        
        /********************************************************************/
        // nesta tomada de decisao, o aluno precisa tirar mais que 5 para aprovar, senao estara reprovad
        if (notaAluno > 5) {
            System.out.println("Aluno aprovado , com a nota " + notaAluno);            
        } else {
            System.out.println("Aluno reprovado , com nota " + notaAluno);
        }
        
        // colocando uma variavel como media
        int media = 5;
        if (notaAluno >= media) {
            System.out.println("Aluno aprovado , com a nota " + notaAluno);            
        } else {
            System.out.println("Aluno reprovado , com nota " + notaAluno);
        }
        
        

    }
}
