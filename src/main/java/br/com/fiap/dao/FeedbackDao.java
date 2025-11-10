package br.com.fiap.dao;

import br.com.fiap.dto.FeedbackCadastroDto;
import br.com.fiap.enums.TipoAvaliacaoEnum;
import br.com.fiap.models.Feedback;
import jakarta.enterprise.context.ApplicationScoped;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
@ApplicationScoped
public class FeedbackDao {

    private static final String INSERT_SQL = """
        INSERT INTO TBL_FEEDBACK
        (ID_FEEDBACK, TIPO_AVALIACAO_FEEDBACK, COMENTARIO_FEEDBACK, FK_PACIENTE)
        VALUES (?, ?, ?, ?)
        """;

    private static final String SELECT_BY_ID_SQL = """
        SELECT ID_FEEDBACK, TIPO_AVALIACAO_FEEDBACK, COMENTARIO_FEEDBACK, FK_PACIENTE
        FROM TBL_FEEDBACK
        WHERE ID_FEEDBACK = ?
        """;

    private static final String SELECT_BY_PACIENTE_SQL = """
        SELECT ID_FEEDBACK, TIPO_AVALIACAO_FEEDBACK, COMENTARIO_FEEDBACK
        FROM TBL_FEEDBACK
        WHERE FK_PACIENTE = ?
        """;

    private static final String UPDATE_SQL = """
        UPDATE TBL_FEEDBACK
        SET TIPO_AVALIACAO_FEEDBACK = ?, COMENTARIO_FEEDBACK = ?
        WHERE ID_FEEDBACK = ?
        """;

    private static final String DELETE_BY_ID_SQL = """
        DELETE FROM TBL_FEEDBACK WHERE ID_FEEDBACK = ?
        """;

    private static final String DELETE_BY_PACIENTE_SQL = """
        DELETE FROM TBL_FEEDBACK WHERE FK_PACIENTE = ?
        """;

    public void cadastrarFeedback(FeedbackCadastroDto feedback, int idPaciente) {
        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement ps = conn.prepareStatement(INSERT_SQL)) {

            ps.setInt(1, feedback.getIdFeedback());
            ps.setString(2, feedback.getTipoAvaliacao().name()); // Armazenando o tipo de avaliação
            ps.setString(3, feedback.getComentario());
            ps.setInt(4, idPaciente);
            ps.executeUpdate();

            System.out.println("Feedback cadastrado com sucesso!");

        } catch (SQLException e) {
            System.err.println("Erro ao cadastrar feedback: " + e.getMessage());
        }
    }

    public Feedback buscarPorId(int idFeedback) {
        Feedback feedback = null;

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement ps = conn.prepareStatement(SELECT_BY_ID_SQL)) {

            ps.setInt(1, idFeedback);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    feedback = new Feedback(
                            idFeedback,
                            TipoAvaliacaoEnum.valueOf(rs.getString("TIPO_AVALIACAO_FEEDBACK")),
                            rs.getString("COMENTARIO_FEEDBACK"),
                            rs.getInt("ID_FEEDBACK")
                    );
                }
            }

        } catch (SQLException e) {
            System.err.println("Erro ao buscar feedback: " + e.getMessage());
        }

        return feedback;
    }

    public List<Feedback> listarPorPaciente(int idPaciente) {
        List<Feedback> feedbacks = new ArrayList<>();

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement ps = conn.prepareStatement(SELECT_BY_PACIENTE_SQL)) {

            ps.setInt(1, idPaciente);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Feedback feedback = new Feedback(
                            rs.getInt("ID_FEEDBACK"),
                            TipoAvaliacaoEnum.valueOf(rs.getString("TIPO_AVALIACAO_FEEDBACK")),
                            rs.getString("COMENTARIO_FEEDBACK"),
                            idPaciente
                    );
                    feedbacks.add(feedback);
                }
            }

        } catch (SQLException e) {
            System.err.println("Erro ao listar feedbacks: " + e.getMessage());
        }

        return feedbacks;
    }

    public void atualizarFeedback(int idFeedback, TipoAvaliacaoEnum tipo, String comentario) {
        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement ps = conn.prepareStatement(UPDATE_SQL)) {

            ps.setString(1, tipo.name());
            ps.setString(2, comentario);
            ps.setInt(3, idFeedback);

            ps.executeUpdate();
            System.out.println("Feedback atualizado com sucesso!");

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar feedback: " + e.getMessage());
        }
    }

    public void deletarFeedback(int idFeedback) {
        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement ps = conn.prepareStatement(DELETE_BY_ID_SQL)) {

            ps.setInt(1, idFeedback);
            ps.executeUpdate();
            System.out.println("Feedback removido.");

        } catch (SQLException e) {
            System.err.println("Erro ao deletar feedback: " + e.getMessage());
        }
    }

    public void deletarFeedbacksPorPaciente(int idPaciente) {
        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement ps = conn.prepareStatement(DELETE_BY_PACIENTE_SQL)) {

            ps.setInt(1, idPaciente);
            ps.executeUpdate();
            System.out.println("Todos os feedbacks do paciente foram removidos.");

        } catch (SQLException e) {
            System.err.println("Erro ao deletar feedbacks do paciente: " + e.getMessage());
        }
    }
}
