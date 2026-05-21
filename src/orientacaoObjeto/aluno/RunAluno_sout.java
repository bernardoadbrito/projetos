package orientacaoObjeto.aluno;

public class RunAluno_sout {

    public static void main(String[] args) {

        String nome = "Mateus";
        int idade = 14;
        String curso = "Java";
        String professor = "Fabio";
        System.out.println("----------------------");
        System.out.println("O Aluno " + nome + " cursa " + curso + " com " + professor);

        String nome1 = "Vitor";
        int idade1 = 14;
        String curso1 = "Java";
        String professor1 = "Fabio";
        System.out.println("----------------------");
        System.out.println("O Aluno " + nome1 + " cursa " + curso1 + " com " + professor1);

        String nome2 = "Gabriel";
        int idade2 = 14;
        String curso2 = "Java";
        String professor2 = "Fabio";
        System.out.println("----------------------");
        System.out.println("O Aluno " + nome2 + " cursa " + curso2 + " com " + professor2);

        aluno("Thiago", "Java", "Fabio");
        aluno1("Henrique", "Java");
        aluno3("Renan", "Fabio");
    }

    public static void aluno(String nome, String curso, String professor) {
        System.out.println("----------------------");
        System.out.println("O Aluno " + nome + " cursa " + curso + " com " + professor);
    }

    public static void aluno1(String nome, String curso) {
        System.out.println("----------------------");
        System.out.println("O Aluno " + nome + " cursa " + curso);
    }

    public static void aluno3(String nome, String professor) {
        System.out.println("----------------------");
        System.out.println("O Aluno " + nome + " faz curso com o professor " + professor);
    }
}
