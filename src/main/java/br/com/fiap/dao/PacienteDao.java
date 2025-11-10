package br.com.fiap.dao;

import br.com.fiap.enums.SexoEnum;
import br.com.fiap.models.Paciente;
import jakarta.enterprise.context.ApplicationScoped;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
@ApplicationScoped
public class PacienteDao {

    private static final String INSERT_SQL = """
        INSERT INTO TBL_PACIENTE 
        (ID_PACIENTE, NOME_PACIENTE, CPF_PACIENTE, EMAIL_PACIENTE, SENHA_PACIENTE, SEXO_PACIENTE)
        VALUES (?, ?, ?, ?, ?, ?)
        """;

    private static final String SELECT_BY_ID_SQL = """
        SELECT *
        FROM TBL_PACIENTE
        WHERE ID_PACIENTE = ?
        """;

    private static final String UPDATE_SQL = """
        UPDATE TBL_PACIENTE
        SET NOME_PACIENTE = ?, CPF_PACIENTE = ?, EMAIL_PACIENTE = ?, SENHA_PACIENTE = ?, 
            SEXO_PACIENTE = ?
        WHERE ID_PACIENTE = ?
        """;

    private static final String SELECT_ALL_SQL = """
        SELECT *
        FROM TBL_PACIENTE
        """;

    public void cadastrarPaciente(Paciente paciente) {
        try (Connection conexao = ConnectionFactory.obterConexao();
             PreparedStatement ps = conexao.prepareStatement(INSERT_SQL)) {

            ps.setInt(1, paciente.getId());
            ps.setString(2, paciente.getNome());
            ps.setString(3, paciente.getCpf());
            ps.setString(4, paciente.getEmail());
            ps.setString(5, paciente.getSenha());
            ps.setString(6, String.valueOf(paciente.getSexo()));

            ps.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Erro ao cadastrar paciente: " + e.getMessage());
        }
    }

    public Paciente buscarPorId(int idPaciente) {
        Paciente paciente = null;

        try (Connection conexao = ConnectionFactory.obterConexao();
             PreparedStatement ps = conexao.prepareStatement(SELECT_BY_ID_SQL)) {

            ps.setInt(1, idPaciente);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    paciente = new Paciente();
                    paciente.setId(rs.getInt("ID_PACIENTE"));
                    paciente.setNome(rs.getString("NOME_PACIENTE"));
                    paciente.setCpf(rs.getString("CPF_PACIENTE"));
                    paciente.setEmail(rs.getString("EMAIL_PACIENTE"));
                    paciente.setSenha(rs.getString("SENHA_PACIENTE"));
                    paciente.setSexo(SexoEnum.valueOf(rs.getString("SEXO_PACIENTE").toUpperCase()));  // Mapeamento correto para enum SexoEnum

                }
            }

        } catch (SQLException e) {
            System.err.println("Erro ao buscar paciente: " + e.getMessage());
        }

        return paciente;
    }

    public void atualizarPaciente(Paciente paciente) {
        try (Connection conexao = ConnectionFactory.obterConexao();
             PreparedStatement ps = conexao.prepareStatement(UPDATE_SQL)) {

            ps.setString(1, paciente.getNome());
            ps.setString(2, paciente.getCpf());
            ps.setString(3, paciente.getEmail());
            ps.setString(4, paciente.getSenha());
            ps.setString(5, String.valueOf(paciente.getSexo()));

            ps.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Erro ao atualizar paciente: " + e.getMessage());
        }
    }

    public void deletarPaciente(int idPaciente) {
        try (Connection conexao = ConnectionFactory.obterConexao()) {
            //apagando consulta
            String deleteConsulta = "delete from tbl_consulta where FK_PACIENTE = ?";
            PreparedStatement psConsulta = conexao.prepareStatement(deleteConsulta);
            psConsulta.setInt(1, idPaciente);
            psConsulta.executeUpdate();


            //apagando o feedback
            String deleteFeedback = "delete from tbl_feedback where fk_paciente = ?";
            PreparedStatement psFeedback = conexao.prepareStatement(deleteFeedback);
            psFeedback.setInt(1, idPaciente);
            psFeedback.executeUpdate();

            //apagando o paciente
            String delete_sql = """
            DELETE FROM TBL_PACIENTE WHERE ID_PACIENTE = ?
            """;
            PreparedStatement ps = conexao.prepareStatement(delete_sql);
            ps.setInt(1, idPaciente);
            ps.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Erro ao deletar paciente: " + e.getMessage());
        }
    }

    public List<Paciente> listarPacientes() {
        List<Paciente> pacientes = new ArrayList<>();

        try (Connection conexao = ConnectionFactory.obterConexao();
             PreparedStatement ps = conexao.prepareStatement(SELECT_ALL_SQL);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Paciente paciente = new Paciente();
                paciente.setId(rs.getInt("ID_PACIENTE"));
                paciente.setNome(rs.getString("NOME_PACIENTE"));
                paciente.setCpf(rs.getString("CPF_PACIENTE"));
                paciente.setEmail(rs.getString("EMAIL_PACIENTE"));
                paciente.setSenha(rs.getString("SENHA_PACIENTE"));
                paciente.setSexo(SexoEnum.valueOf(rs.getString("SEXO_PACIENTE").toUpperCase()));

                pacientes.add(paciente);
            }

        } catch (SQLException e) {
            System.err.println("Erro ao listar pacientes: " + e.getMessage());
        }

        return pacientes;
    }
}
