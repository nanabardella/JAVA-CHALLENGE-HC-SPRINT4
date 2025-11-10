package br.com.fiap.dao;

import br.com.fiap.enums.SexoEnum;
import br.com.fiap.models.Medico;
import jakarta.enterprise.context.ApplicationScoped;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
@ApplicationScoped
public class MedicoDao {

    private static final String INSERT_SQL = """
        INSERT INTO TBL_MEDICO
        (ID_MEDICO, NOME_MEDICO, EMAIL_MEDICO, CPF_MEDICO, SENHA_MEDICO, ESPECIALIZACAO_MEDICO, SEXO_MEDICO)
        VALUES (?, ?, ?, ?, ?, ?, ?)
        """;

    private static final String SELECT_BY_ID_SQL = """
        SELECT ID_MEDICO, NOME_MEDICO, EMAIL_MEDICO, CPF_MEDICO, SENHA_MEDICO,
               ESPECIALIZACAO_MEDICO, SEXO_MEDICO
        FROM TBL_MEDICO
        WHERE ID_MEDICO = ?
        """;

    private static final String SELECT_ALL_SQL = """
        SELECT ID_MEDICO, NOME_MEDICO, EMAIL_MEDICO, CPF_MEDICO, SENHA_MEDICO,
               ESPECIALIZACAO_MEDICO, SEXO_MEDICO
        FROM TBL_MEDICO
        """;

    private static final String UPDATE_SQL = """
        UPDATE TBL_MEDICO
        SET NOME_MEDICO = ?, EMAIL_MEDICO = ?, CPF_MEDICO = ?, SENHA_MEDICO = ?, 
            ESPECIALIZACAO_MEDICO = ?, SEXO_MEDICO = ?
        WHERE ID_MEDICO = ?
        """;

    private static final String DELETE_SQL = """
        DELETE FROM TBL_MEDICO WHERE ID_MEDICO = ?
        """;

    public void cadastrarMedico(Medico medico) {
        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement ps = conn.prepareStatement(INSERT_SQL)) {

            ps.setInt(1, medico.getId());
            ps.setString(2, medico.getNome());
            ps.setString(3, medico.getEmail());
            ps.setString(4, medico.getCpf());
            ps.setString(5, medico.getSenha());
            ps.setString(6, medico.getEspecializacao());
            ps.setString(7, String.valueOf(medico.getSexo()));
            ps.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Erro ao cadastrar médico: " + e.getMessage());
        }
    }

    public Medico buscarPorId(int idMedico) {
        Medico medico = null;

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement ps = conn.prepareStatement(SELECT_BY_ID_SQL)) {

            ps.setInt(1, idMedico);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    medico = new Medico(
                            rs.getString("NOME_MEDICO"),
                            rs.getString("EMAIL_MEDICO"),
                            rs.getString("CPF_MEDICO"),
                            rs.getString("SENHA_MEDICO"),
                            SexoEnum.valueOf(rs.getString("SEXO_MEDICO").toUpperCase()), // Enums para o sexo
                            rs.getString("ESPECIALIZACAO_MEDICO")
                    );
                    medico.setId(rs.getInt("ID_MEDICO"));
                }
            }

        } catch (SQLException e) {
            System.err.println("Erro ao buscar médico: " + e.getMessage());
        }

        return medico;
    }

    public List<Medico> listarMedicos() {
        List<Medico> medicos = new ArrayList<>();

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement ps = conn.prepareStatement(SELECT_ALL_SQL);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Medico medico = new Medico(
                        rs.getString("NOME_MEDICO"),
                        rs.getString("EMAIL_MEDICO"),
                        rs.getString("CPF_MEDICO"),
                        rs.getString("SENHA_MEDICO"),
                        SexoEnum.valueOf(rs.getString("SEXO_MEDICO").toUpperCase()), // Enums para o sexo
                        rs.getString("ESPECIALIZACAO_MEDICO")
                );
                medico.setId(rs.getInt("ID_MEDICO"));
                medicos.add(medico);
            }

        } catch (SQLException e) {
            System.err.println("Erro ao listar médicos: " + e.getMessage());
        }

        return medicos;
    }

    public void atualizarMedico(Medico medico) {
        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement ps = conn.prepareStatement(UPDATE_SQL)) {

            ps.setString(1, medico.getNome());
            ps.setString(2, medico.getEmail());
            ps.setString(3, medico.getCpf());
            ps.setString(4, medico.getSenha());
            ps.setString(5, medico.getEspecializacao());
            ps.setString(6, String.valueOf(medico.getSexo()));
            ps.setInt(7, medico.getId());
            ps.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Erro ao atualizar médico: " + e.getMessage());
        }
    }

    public void deletarMedico(int idMedico) {
        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement ps = conn.prepareStatement(DELETE_SQL)) {

            ps.setInt(1, idMedico);
            ps.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Erro ao deletar médico: " + e.getMessage());
        }
    }
}
