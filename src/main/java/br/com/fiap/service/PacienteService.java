package br.com.fiap.service;

import br.com.fiap.dao.PacienteDao;
import br.com.fiap.models.Paciente;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;
@ApplicationScoped
public class PacienteService {
    @Inject
    PacienteDao pacienteDao;

    public void cadastrarPaciente(Paciente paciente) {
        pacienteDao.cadastrarPaciente(paciente);
    }

    public void atualizarPaciente(Paciente paciente) {
        pacienteDao.atualizarPaciente(paciente);
    }

    public void deletarPaciente(int idPaciente) {
        pacienteDao.deletarPaciente(idPaciente);
    }

    public Paciente buscarPacientePorId(int idPaciente) {
        return pacienteDao.buscarPorId(idPaciente);
    }

    public List<Paciente> listarTodosPacientes() {
        return pacienteDao.listarPacientes();
    }
}
