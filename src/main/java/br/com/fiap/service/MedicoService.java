package br.com.fiap.service;

import br.com.fiap.dao.MedicoDao;
import br.com.fiap.models.Medico;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;
@ApplicationScoped
public class MedicoService {
    @Inject
    MedicoDao dao;

    public void cadastrarMedico(Medico medico) {
        dao.cadastrarMedico(medico);
    }

    public List<Medico> listarMedicos() {
        return dao.listarMedicos();
    }

    public Medico buscarMedico(int idMedico) {
        return dao.buscarPorId(idMedico);
    }

    public void atualizarMedico(Medico medico) {
        dao.atualizarMedico(medico);
    }

    public void deletarMedico(int idMedico) {
        dao.deletarMedico(idMedico);
    }
}
