package orientacaoObjeto.pessoa;

public class Run_Pessoa {

    /* Metodo Main - para iniciar nossa Aplicação */
    public static void main(String[] args) {
/*          
        System.out.println("-------- PESSOA --------");
        Pessoa pessoa = new Pessoa();
        pessoa.setNome("Mateus");
        pessoa.setEndereco("Rua das Aleluias, 55");
        pessoa.setCidade("Sumare");
        pessoa.setBairro("Amem");
        pessoa.setCep(13500699);
        pessoa.setCPF("123.456.789-10");
        System.out.println("Nome: " + pessoa.getNome());
        System.out.println("Endereço: " + pessoa.getEndereco());
        System.out.println("Cidade: " + pessoa.getCidade());
        System.out.println("Bairro: " + pessoa.getBairro());
        System.out.println("CEP: " + pessoa.getCep());
        System.out.println("CPF: " + pessoa.getCPF());*/
 /*         
        System.out.println("-------- PESSOA --------");
        Pessoa pessoa1 = new Pessoa();
        pessoa1.setNome("Mateus S/A");
        pessoa1.setEndereco("Rua das Gezuinas, 98");
        pessoa1.setCidade("Sumare");
        pessoa1.setBairro("Camomila");
        pessoa1.setCep(13500544);
        pessoa1.setCNPJ("05.458.965/0001-55");
        System.out.println("Nome: " + pessoa1.getNome());
        System.out.println("Endereço: " + pessoa1.getEndereco());
        System.out.println("Cidade: " + pessoa1.getCidade());
        System.out.println("Bairro: " + pessoa1.getBairro());
        System.out.println("CEP: " + pessoa1.getCep());
        System.out.println("CNPJ: " + pessoa1.getCNPJ());*/
        
        System.out.println("-------- PESSOA JURIDICA--------");
        Pessoa_Juridica pj = new Pessoa_Juridica();
        pj.setNome("Mateus S/A");
        pj.setCNPJ("01.123.456.0001/55");
        System.out.println("Nome: " + pj.getNome());
        System.out.println("CNPJ: " + pj.getCNPJ());


    }
}
