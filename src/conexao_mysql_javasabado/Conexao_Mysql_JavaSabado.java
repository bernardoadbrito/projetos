package conexao_mysql_javasabado;

import java.sql.*;
import javax.swing.JOptionPane;

public class Conexao_Mysql_JavaSabado {

    /**
     * ********* Criar metodo para conectar ao Banco de Dados **********
     */
    /* endereço - IP | porta do banco de dados  */
    private static final String enderecoPorta = "//localhost:3306/";
    /* nome do banco de dados */
    private static final String nomeBancoDados = "clinica";
    /* usuario de acesso ao banco de dados */
    private static final String usuarioBancoDados = "root";
    /* senha de acesso ao banco de dados */
    private static final String senhaBancoDados = "";

    /**
     * ********* conexao com o Banco de Dados **********
     */
    /* driver do tipo do banco de dados ( Mysql , Sql, MariaDB ) */
    private static final String driverMysql = "com.mysql.jdbc.Driver";

    /**
     * ********* tratando erro SSL **********
     * ?useTimezone=true&serverTimezone=UTC&useSSL=false
     */
    private static final String corrigeErroSSL = "?useTimezone=true&serverTimezone=UTC&useSSL=false";

    /* concatenação da conexao com o Banco de Dados*/
    // jdbc:mysql://127.0.0.1:3306/clinica
    private static final String concatenacaoConexao = "jdbc:mysql:" + enderecoPorta + nomeBancoDados + corrigeErroSSL;

    // Criando metodo para conectar
    public static Connection Conectar() throws ClassNotFoundException, SQLException {
        Class.forName(driverMysql);
        return DriverManager.getConnection(concatenacaoConexao, usuarioBancoDados, senhaBancoDados);
    }

    public static void conectandoBancoDados() throws ClassNotFoundException, SQLException {
        if (Conectar() != null) {
            System.out.println("Conexão com o Banco de Dados OK ");
            JOptionPane.showMessageDialog(null, "Conexao OK", "Banco de Dados",
                    JOptionPane.WARNING_MESSAGE);
        }else {
            System.out.println("Conexão com o Banco de Dados com problemas ");
            JOptionPane.showMessageDialog(null, "Conexao N-OK", "Banco de Dados",
                    JOptionPane.WARNING_MESSAGE);
        }

    }

    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        conectandoBancoDados();
    }// fecha metodo Main

}// fecha classe
