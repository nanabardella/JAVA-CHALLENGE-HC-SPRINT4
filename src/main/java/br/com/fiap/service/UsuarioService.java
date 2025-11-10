package br.com.fiap.service;

import br.com.fiap.dao.UsuarioDao;
import br.com.fiap.models.Usuario;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;

@ApplicationScoped
public class UsuarioService {
    @Inject
    UsuarioDao dao;

    public boolean cadastrarUsuario(Usuario usuario) {
        if (usuario == null || usuario.getCpf() == null || dao.existeCpf(usuario.getCpf())) {
            return false;
        }
        dao.cadastrarUsuario(usuario);
        return true;
    }

    public Usuario buscarUsuario(int idUsuario) {
        return dao.buscarPorId(idUsuario);
    }

    public List<Usuario> listarUsuarios() {
        return dao.listarUsuarios();
    }

    public boolean atualizarUsuario(int idUsuario, Usuario usuarioAtualizado) {
        Usuario usuarioExistente = dao.buscarPorId(idUsuario);

        if (usuarioExistente == null) {
            return false;
        }

        usuarioExistente.setNome(usuarioAtualizado.getNome());
        usuarioExistente.setCelular(usuarioAtualizado.getCelular());
        usuarioExistente.setEmail(usuarioAtualizado.getEmail());
        usuarioExistente.setCpf(usuarioAtualizado.getCpf());
        usuarioExistente.setSenha(usuarioAtualizado.getSenha());
        usuarioExistente.setSexo(usuarioAtualizado.getSexo());
        usuarioExistente.setTipoUsuario(usuarioAtualizado.getTipoUsuario());

        dao.atualizarUsuario(usuarioExistente);
        return true;
    }

    public boolean deletarUsuario(int idUsuario) {
        Usuario usuarioExistente = dao.buscarPorId(idUsuario);

        if (usuarioExistente == null) {
            return false;
        }

        dao.deletarUsuario(idUsuario);
        return true;
    }
}
