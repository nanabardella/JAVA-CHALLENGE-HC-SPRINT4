package br.com.fiap.dao;

import br.com.fiap.enums.SexoEnum;
import br.com.fiap.enums.TipoUsuarioEnum;
import br.com.fiap.models.Medico;
import br.com.fiap.models.Paciente;
import br.com.fiap.models.Usuario;
import jakarta.enterprise.context.ApplicationScoped;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
@ApplicationScoped
public class UsuarioDao {

    public void cadastrarUsuario(Usuario usuario) {
        String sql = """
            INSERT INTO TBL_USUARIO
            (ID_USUARIO, NOME_USUARIO, CELULAR_USUARIO, EMAIL_USUARIO, CPF_USUARIO, SENHA_USUARIO, TIPO_USUARIO, SEXO_USUARIO)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?)
        """;

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, usuario.getId());
            ps.setString(2, usuario.getNome());
            ps.setString(3, usuario.getCelular());
            ps.setString(4, usuario.getEmail());
            ps.setString(5, usuario.getCpf());
            ps.setString(6, usuario.getSenha());
            ps.setString(7, usuario.getTipoUsuario().name());
            ps.setString(8, usuario.getSexo().name());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Usuario buscarPorId(int idUsuario) {
        String sql = """
            SELECT ID_USUARIO, NOME_USUARIO, CELULAR_USUARIO, EMAIL_USUARIO, CPF_USUARIO, SENHA_USUARIO,
                   TIPO_USUARIO, SEXO_USUARIO, FK_MEDICO
            FROM TBL_USUARIO
            WHERE ID_USUARIO = ?
        """;

        Usuario usuario = null;

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idUsuario);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    TipoUsuarioEnum tipo = TipoUsuarioEnum.valueOf(rs.getString("TIPO_USUARIO"));

                    if (tipo == TipoUsuarioEnum.MEDICO) {
                        usuario = new Medico();
                    } else if (tipo == TipoUsuarioEnum.PACIENTE) {
                        usuario = new Paciente();
                    }

                    usuario.setId(rs.getInt("ID_USUARIO"));
                    usuario.setNome(rs.getString("NOME_USUARIO"));
                    usuario.setCelular(rs.getString("CELULAR_USUARIO"));
                    usuario.setEmail(rs.getString("EMAIL_USUARIO"));
                    usuario.setCpf(rs.getString("CPF_USUARIO"));
                    usuario.setSenha(rs.getString("SENHA_USUARIO"));
                    usuario.setSexo(SexoEnum.valueOf(rs.getString("SEXO_USUARIO").toUpperCase())); // CORRIGIDO
                    usuario.setTipoUsuario(tipo);

                    if (tipo == TipoUsuarioEnum.MEDICO) {
                        int idMedico = rs.getInt("FK_MEDICO");
                        if (!rs.wasNull()) {
                            Medico medico = new Medico();
                            medico.setId(idMedico);
                            ((Medico) usuario).setId(medico.getId());
                        }
                    }
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return usuario;
    }

    public List<Usuario> listarUsuarios() {
        List<Usuario> usuarios = new ArrayList<>();
        String sql = """
            SELECT ID_USUARIO, NOME_USUARIO, CELULAR_USUARIO, EMAIL_USUARIO, CPF_USUARIO, SENHA_USUARIO,
                   TIPO_USUARIO, SEXO_USUARIO, FK_MEDICO
            FROM TBL_USUARIO
        """;

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                TipoUsuarioEnum tipo = TipoUsuarioEnum.valueOf(rs.getString("TIPO_USUARIO"));
                Usuario usuario = null;

                if (tipo == TipoUsuarioEnum.MEDICO) {
                    usuario = new Medico();
                } else if (tipo == TipoUsuarioEnum.PACIENTE) {
                    usuario = new Paciente();
                }

                usuario.setId(rs.getInt("ID_USUARIO"));
                usuario.setNome(rs.getString("NOME_USUARIO"));
                usuario.setCelular(rs.getString("CELULAR_USUARIO"));
                usuario.setEmail(rs.getString("EMAIL_USUARIO"));
                usuario.setCpf(rs.getString("CPF_USUARIO"));
                usuario.setSenha(rs.getString("SENHA_USUARIO"));
                usuario.setSexo(SexoEnum.valueOf(rs.getString("SEXO_USUARIO").toUpperCase())); // CORRIGIDO
                usuario.setTipoUsuario(tipo);

                if (tipo == TipoUsuarioEnum.MEDICO) {
                    int idMedico = rs.getInt("FK_MEDICO");
                    if (!rs.wasNull()) {
                        Medico medico = new Medico();
                        medico.setId(idMedico);
                        ((Medico) usuario).setId(medico.getId());
                    }
                }

                usuarios.add(usuario);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return usuarios;
    }

    public void atualizarUsuario(Usuario usuario) {
        String sql = """
            UPDATE TBL_USUARIO
            SET NOME_USUARIO = ?, CELULAR_USUARIO = ?, EMAIL_USUARIO = ?, SENHA_USUARIO = ?, SEXO_USUARIO = ?, TIPO_USUARIO = ?, FK_MEDICO = ?
            WHERE ID_USUARIO = ?
        """;

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, usuario.getNome());
            ps.setString(2, usuario.getCelular());
            ps.setString(3, usuario.getEmail());
            ps.setString(4, usuario.getSenha());
            ps.setString(5, usuario.getSexo().name());
            ps.setString(6, usuario.getTipoUsuario().name());

            if (usuario.getTipoUsuario() == TipoUsuarioEnum.MEDICO) {
                ps.setInt(7, usuario.getId());
            } else {
                ps.setNull(7, Types.INTEGER);
            }

            ps.setInt(8, usuario.getId());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deletarUsuario(int idUsuario) {
        String sqlTabelaAssociativa = "DELETE FROM TBL_USUARIO_HISTORICO\n" +
                "        WHERE ID_HISTORICO IN (\n" +
                "            SELECT ID_HISTORICO FROM TBL_HISTORICO WHERE FK_USUARIO = ?\n" +
                "        )";
        String sqlHistorico = "delete from tbl_historico where fk_usuario = ?";
        String sql = "DELETE FROM TBL_USUARIO WHERE ID_USUARIO = ?";

        try (Connection conn = ConnectionFactory.obterConexao()) {
            PreparedStatement psTabelaAssoc = conn.prepareStatement(sqlTabelaAssociativa);
            psTabelaAssoc.setInt(1, idUsuario);
            psTabelaAssoc.executeUpdate();

            PreparedStatement psHistorico = conn.prepareStatement(sqlHistorico);
            psHistorico.setInt(1, idUsuario);
            psHistorico.executeUpdate();

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, idUsuario);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public boolean existeCpf(String cpf) {
        String sql = "SELECT 1 FROM TBL_USUARIO WHERE CPF_USUARIO = ?";

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, cpf);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public void deletarFeedbackPorCpf(String cpfFb) {
        String sql = """
        DELETE FROM TBL_FEEDBACK
        WHERE ID_USUARIO = (SELECT ID_USUARIO FROM TBL_USUARIO WHERE CPF_USUARIO = ?)
    """;

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, cpfFb);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deletarUsuarioPorCpf(String cpfConta) {
        String sql = "DELETE FROM TBL_USUARIO WHERE CPF_USUARIO = ?";

        try (Connection conn = ConnectionFactory.obterConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, cpfConta);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
