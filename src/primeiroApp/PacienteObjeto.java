package primeiroApp;

    /**
     ** Caracteristica do Paciente no Banco de Dados ** id -> referente ao
     * identificador do Banco de Dados nome -> nome do Paciente no Banco de
     * Dados peso -> peso do Paciente no Banco de Dados altura -> Altura do
     * Paciente do Banco de Dados
     */  
    
public class PacienteObjeto {
    
    /**
     * Criando as Caracteristicas do Objeto
     */
    int id; // criando a cararistica no Programa como temos no Banco de Dados
    String nome; // criando a cararistica no Programa como temos no Banco de Dados
    float peso; // criando a cararistica no Programa como temos no Banco de Dados
    float altura; // criando a cararistica no Programa como temos no Banco de Dados

    /**
     * Metodo Construtor vazio Metodo 
     * Construtor com os Argumentos 
     * Metodos Getters|Setters
     */
    public PacienteObjeto() {
    }

    public PacienteObjeto(int id, String nome, float peso, float altura) {
        this.id = id;
        this.nome = nome;
        this.peso = peso;
        this.altura = altura;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public float getPeso() {
        return peso;
    }

    public void setPeso(float peso) {
        this.peso = peso;
    }

    public float getAltura() {
        return altura;
    }

    public void setAltura(float altura) {
        this.altura = altura;
    }

}
