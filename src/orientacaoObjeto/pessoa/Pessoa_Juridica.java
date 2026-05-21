package orientacaoObjeto.pessoa;

/* CLASSE FILHA "Pessoa_Juridica" - HENRANÇA DA CLASSE PAI "Pessoa" com (EXTENDS)*/
public class Pessoa_Juridica extends Pessoa{

    /* somente o atributo que vai diferenciar da classe PAI*/
    public String CNPJ;

    public Pessoa_Juridica() {
    }

    public Pessoa_Juridica(String CNPJ) {
        this.CNPJ = CNPJ;
    }

    public Pessoa_Juridica(String CNPJ, String nome, String endereco, String bairro, String cidade, int cep) {
        super(nome, endereco, bairro, cidade, cep);
        this.CNPJ = CNPJ;
    }

    public String getCNPJ() {
        return CNPJ;
    }

    public void setCNPJ(String CNPJ) {
        this.CNPJ = CNPJ;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public int getCep() {
        return cep;
    }

    public void setCep(int cep) {
        this.cep = cep;
    }
    
    

}
