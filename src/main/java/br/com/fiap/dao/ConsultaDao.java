package br.com.fiap.dao;

import br.com.fiap.dto.ConsultaDto;
import br.com.fiap.dto.ConsultaResponseDto;
import br.com.fiap.models.Consulta;
import jakarta.enterprise.context.ApplicationScoped;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class ConsultaDao {

    public void cadastrarConsulta(Consulta consulta) {
        String sql = """
        INSERT INTO TBL_CONSULTA 
        (ID_CONSULTA, DATA_HORA_CONSULTA, NOME_MEDICO_CONSULTA, NOME_PACIENTE_CONSULTA, FK_MEDICO, FK_PACIENTE)
        VALUES (?, ?, ?, ?, ?, ?)
        """;

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, consulta.getId());
            ps.setTimestamp(2, Timestamp.valueOf(consulta.getDataHora()));
            ps.setString(3, consulta.getMedico().getNome());
            ps.setString(4, consulta.getPaciente().getNome());
            ps.setInt(5, consulta.getMedico().getId());
            ps.setInt(6, consulta.getPaciente().getId());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public ConsultaResponseDto buscarPorId(int idConsulta) {
        String sql = """
                SELECT c.ID_CONSULTA, c.DATA_HORA_CONSULTA, c.NOME_MEDICO_CONSULTA, c.NOME_PACIENTE_CONSULTA,
                       c.FK_MEDICO, c.FK_PACIENTE,
                       m.ID_MEDICO, m.NOME_MEDICO,
                       p.ID_PACIENTE, p.NOME_PACIENTE
                FROM TBL_CONSULTA c
                LEFT JOIN TBL_MEDICO m ON m.ID_MEDICO = c.FK_MEDICO
                LEFT JOIN TBL_PACIENTE p ON p.ID_PACIENTE = c.FK_PACIENTE
                WHERE c.ID_CONSULTA = ?
                """;

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idConsulta);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    ConsultaResponseDto consulta = new ConsultaResponseDto(
                            rs.getInt("ID_CONSULTA"),
                            rs.getTimestamp("DATA_HORA_CONSULTA").toLocalDateTime(),
                            rs.getString("NOME_MEDICO_CONSULTA"),
                            rs.getString("NOME_PACIENTE_CONSULTA")
                    );
                    return consulta;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    public void deletarConsulta(int idConsulta) {
        String sql = "DELETE FROM TBL_CONSULTA WHERE ID_CONSULTA = ?";

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idConsulta);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void alterarConsulta(int id, ConsultaDto consulta) {
        String sql = """
        UPDATE TBL_CONSULTA
        SET DATA_HORA_CONSULTA = ?,
            NOME_MEDICO_CONSULTA = ?,
            NOME_PACIENTE_CONSULTA = ?,
            FK_MEDICO = ?,
            FK_PACIENTE = ?
        WHERE ID_CONSULTA = ?
        """;

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setTimestamp(1, Timestamp.valueOf(consulta.getDataHora()));
            ps.setString(2, consulta.getMedico().getNome());
            ps.setString(3, consulta.getPaciente().getNome());
            ps.setInt(4, consulta.getMedico().getId());
            ps.setInt(5, consulta.getPaciente().getId());
            ps.setInt(6, id);

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<ConsultaResponseDto> listarConsultas() {
        List<ConsultaResponseDto> consultas = new ArrayList<>();
        String sql = """
                SELECT c.ID_CONSULTA, c.DATA_HORA_CONSULTA, c.NOME_MEDICO_CONSULTA, c.NOME_PACIENTE_CONSULTA,
                       c.FK_MEDICO, c.FK_PACIENTE,
                       m.ID_MEDICO, m.NOME_MEDICO,
                       p.ID_PACIENTE, p.NOME_PACIENTE
                FROM TBL_CONSULTA c
                LEFT JOIN TBL_MEDICO m ON m.ID_MEDICO = c.FK_MEDICO
                LEFT JOIN TBL_PACIENTE p ON p.ID_PACIENTE = c.FK_PACIENTE
                """;

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                ConsultaResponseDto consulta = new ConsultaResponseDto(
                        rs.getInt("ID_CONSULTA"),
                        rs.getTimestamp("DATA_HORA_CONSULTA").toLocalDateTime(),
                        rs.getString("NOME_MEDICO_CONSULTA"),
                        rs.getString("NOME_PACIENTE_CONSULTA")
                );

                consultas.add(consulta);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return consultas;
    }
}
