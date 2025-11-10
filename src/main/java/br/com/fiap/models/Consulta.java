package br.com.fiap.models;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

public class Consulta {
    private int id;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy HH:mm", timezone = "America/Sao_Paulo")
    private LocalDateTime dataHora;

    private Medico medico;
    private Paciente paciente;

    public Consulta() {}

    public Consulta(LocalDateTime data, Medico medico, Paciente paciente) {
        this.dataHora = data;
        this.medico = medico;
        this.paciente = paciente;
    }

    public Consulta(int id, LocalDateTime dataHora, Medico medico, Paciente paciente) {
        this.id = id;
        this.dataHora = dataHora;
        this.medico = medico;
        this.paciente = paciente;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public Medico getMedico() {
        return medico;
    }

    public void setMedico(Medico medico) {
        this.medico = medico;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public boolean isDataValida() {
        return dataHora != null && dataHora.isAfter(LocalDateTime.now());
    }
}
