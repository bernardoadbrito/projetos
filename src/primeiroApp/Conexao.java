package primeiroApp;

import java.sql.*;
import javax.swing.*;

public class Conexao {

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

    
        public static Connection Conectar2() {
        try {
            Class.forName(driverMysql);
            System.out.println("Conexão realizada com sucesso ! " + concatenacaoConexao);
            return DriverManager.getConnection(concatenacaoConexao, usuarioBancoDados, senhaBancoDados);
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Ocorreu falha na conexão com Banco de Dados, acione equipe de suporte ! ");
            System.out.println("Falha ao Conectar com Banco de Dados: " + "ERRO RETORNADO: " + e.getMessage());
            JOptionPane.showMessageDialog(null, "Falha de Comunicação com Banco de Dados", "WARNING: Conexão com Banco", JOptionPane.WARNING_MESSAGE);
            return null;
        }
    }
    // Criando metodo para conectar
    public static Connection Conectar() throws ClassNotFoundException, SQLException {
        Class.forName(driverMysql);
        System.out.println("Conexao OK - Banco de Dados " + nomeBancoDados);
        return DriverManager.getConnection(concatenacaoConexao, usuarioBancoDados, senhaBancoDados);
    }

    public static void ConectandoBancoDados() throws ClassNotFoundException, SQLException {
        if (Conectar() != null) {
            JOptionPane.showMessageDialog(null, "Conexao OK", "Banco de Dados",
                    JOptionPane.PLAIN_MESSAGE);
            System.out.println("Conectado com sucesso");
        }

        if (Conectar() == null) {
            JOptionPane.showMessageDialog(null, "Conexao N-OK", "Banco de Dados",
                    JOptionPane.WARNING_MESSAGE);
        }
    }

    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        Conectar();
    }// fecha metodo Main

}// fecha classe
