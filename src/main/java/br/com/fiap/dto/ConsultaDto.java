package br.com.fiap.dto;

import br.com.fiap.models.Medico;
import br.com.fiap.models.Paciente;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

public class ConsultaDto {
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy HH:mm", timezone = "America/Sao_Paulo")
    private LocalDateTime dataHora;

    private Medico medico;
    private Paciente paciente;

    public ConsultaDto() {}

    public ConsultaDto(LocalDateTime data, Medico medico, Paciente paciente) {
        this.dataHora = data;
        this.medico = medico;
        this.paciente = paciente;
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
