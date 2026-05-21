package orientacaoObjeto.aluno;

public class Run {

    public static void main(String[] args) {


        /* Instanciar a classe Aluno para criar o objeto -> CHAMAR ELA MANO !!!*/
        Aluno a1 = new Aluno();
        a1.setNome("Fabio");
        a1.setIdade(43);
        a1.setCurso("C#");
        a1.setProfessor("Clovis");
        a1.status();

        Aluno a2 = new Aluno();
        a2.setNome("Victor");
        a2.setIdade(14);
        a2.setCurso("Banco de Dados");
        a2.setProfessor("Thiago");
        a2.status();

    }// fecha Main
}// fecha classe

//        String nome = "Mateus";
//        int idade = 14;
//        String curso = "Java";
//        String professor = "Fabio";
/* Instanciar a classe Aluno para criar o objeto -> CHAMAR ELA MANO !!!*/
//        Aluno aluno1 = new Aluno(nome, idade, curso, professor);/* Construtor com Argumentos */
//        System.out.println("O aluno " + nome + " tem " + idade + " cursa " + curso + " na Evolua com o " + professor);
//       Aluno aluno2 = new Aluno();/* Construtor vazio*/
//       aluno2.nome = "Victor";
 //       System.out.println("Nome do aluno " + aluno2.nome);
