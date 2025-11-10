package br.com.fiap.dto;

import br.com.fiap.enums.TipoAvaliacaoEnum;

public class FeedbackRequestDto {

    private TipoAvaliacaoEnum tipoAvaliacao;
    private String comentario;
    private int idPaciente;

    public FeedbackRequestDto(){}

    public FeedbackRequestDto(TipoAvaliacaoEnum tipoAvaliacao, String comentario, int idPaciente) {
        this.tipoAvaliacao = tipoAvaliacao;
        this.comentario = comentario;
        this.idPaciente = idPaciente;
    }

    public TipoAvaliacaoEnum getTipoAvaliacao() {
        return tipoAvaliacao;
    }

    public void setTipoAvaliacao(TipoAvaliacaoEnum tipoAvaliacao) {
        this.tipoAvaliacao = tipoAvaliacao;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    public int getIdPaciente() {
        return idPaciente;
    }

    public void setIdPaciente(int idPaciente) {
        this.idPaciente = idPaciente;
    }
}
