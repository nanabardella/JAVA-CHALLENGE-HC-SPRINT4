package br.com.fiap.dto;

import br.com.fiap.enums.TipoAvaliacaoEnum;

public class FeedbackResponseDto {

    private int id;
    private TipoAvaliacaoEnum tipoAvaliacao;
    private String comentario;
    private int idPaciente;

    public FeedbackResponseDto(int id, TipoAvaliacaoEnum tipoAvaliacao, String comentario, int idPaciente) {
        this.id = id;
        this.tipoAvaliacao = tipoAvaliacao;
        this.comentario = comentario;
        this.idPaciente = idPaciente;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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
