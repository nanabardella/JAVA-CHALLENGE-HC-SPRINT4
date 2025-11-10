package br.com.fiap.dto;

import br.com.fiap.enums.TipoAvaliacaoEnum;

public class FeedbackCadastroDto {
    private int idFeedback;
    private TipoAvaliacaoEnum tipoAvaliacao;
    private String comentario;
    private int idPaciente;

    public FeedbackCadastroDto(){}

    public FeedbackCadastroDto(int idFeedback, TipoAvaliacaoEnum tipoAvaliacao, String comentario, int idPaciente) {
        this.idFeedback = idFeedback;
        this.tipoAvaliacao = tipoAvaliacao;
        this.comentario = comentario;
        this.idPaciente = idPaciente;
    }

    public int getIdFeedback() {
        return idFeedback;
    }

    public void setIdFeedback(int idFeedback) {
        this.idFeedback = idFeedback;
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
