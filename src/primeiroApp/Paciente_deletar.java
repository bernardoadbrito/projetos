package primeiroApp;

import java.sql.Connection;
import java.sql.*;

public class Paciente_deletar {

    private final Connection conn;
    private PreparedStatement statement;

    public Paciente_deletar() throws ClassNotFoundException, SQLException {
        this.conn = Conexao.Conectar();
    }
//Criando método Deletar

    public int deletar(PacienteObjeto p) {
        try {
            /* Sintaxe SQL do Banco de Dados*/
            String sql = "delete from paciente where id = ?";
            statement = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            statement.setInt(1, p.getId());
            statement.execute();
            System.out.println("Excluido com sucesso !");

        } //        catch (HeadlessException | SQLException e){
        catch (SQLException e) {
            System.out.println("ERRO: " + e.getMessage());
            return -1;
            /* npe => exceção NUllPOinterException*/
        } finally {
            Conexao.Conectar2();
        }
        return 0;
    }

}
