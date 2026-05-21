package orientacaoObjeto.pessoa;

/*
Nome
Endereco
Bairro
Cidade
Cep
CPF - se pessoa Fisica
CNPJ - se pessoa Juridica
 */

/* CLASSE PAI */
public class Pessoa {

    /* Atributos Pessoa*/
    public String nome;
    public String endereco;
    public String bairro;
    public String cidade;
    public int cep;

    public Pessoa() {
    }

    public Pessoa(String nome, String endereco, String bairro, String cidade, int cep) {
        this.nome = nome;
        this.endereco = endereco;
        this.bairro = bairro;
        this.cidade = cidade;
        this.cep = cep;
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
