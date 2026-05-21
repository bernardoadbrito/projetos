package orientacaoObjeto.aluno;

public class Aluno {

    /*
    * 1 - Definir os atributos ( caracteristicas )
    * 2 - Metodo Construtor vazio ( contrução para consumirmos )
    * 3 - Metodo Construtor com Argumentos ( contruir os dados dos atributos ) 
    * 4 - Metodos Getters/Setters
        - Getter -> pegar os dados dos atributos
        - Setter -> passar os dados dos atributos
     */

 /* Definir a caracteristica "atributos" do nosso aluno da Evolua */
    String nome;
    int idade;
    String curso;
    String professor;

    /* criado o Status para imprimir na tela - no Run*/
    public void status() {
        System.out.println("O aluno "
                + this.nome + " tem " + this.idade
                + " anos e cursa " + this.curso
                + " na Evolua com o " + this.professor);
    }

    /* Metodo Construtor vazio ( contrução para consumirmos ) */
    public Aluno() {
    }

    /* Metodo Construtor com Argumentos ( contruir os dados dos atributos )*/
    public Aluno(String nome, int idade, String curso, String professor) {
        this.nome = nome;
        this.idade = idade;
        this.curso = curso;
        this.professor = professor;
    }

    /* Metodos Getters/Setters */
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public String getProfessor() {
        return professor;
    }

    public void setProfessor(String professor) {
        this.professor = professor;
    }

}// fecha a classe
