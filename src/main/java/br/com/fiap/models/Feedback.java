package br.com.fiap.models;

import br.com.fiap.enums.TipoAvaliacaoEnum;

public class Feedback {
    protected int id;
    private TipoAvaliacaoEnum tipoAvaliacao;
    private String comentario;
    private int idPaciente;

    public Feedback(int id, TipoAvaliacaoEnum tipoAvaliacao, String comentario, int idPac) {
        this.id = id;
        this.tipoAvaliacao = tipoAvaliacao;
        this.comentario = comentario;
        this.idPaciente = idPac;
    }

    public Feedback(TipoAvaliacaoEnum tipoAvaliacao, String comentario, int idPac) {
        this.tipoAvaliacao = tipoAvaliacao;
        this.comentario = comentario;
        this.idPaciente = idPac;
    }

    public Feedback(TipoAvaliacaoEnum tipoAvaliacao, String comentario) {
        this.tipoAvaliacao = tipoAvaliacao;
        this.comentario = comentario;
    }

    public Feedback() {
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

    public void atualizarFeedback(TipoAvaliacaoEnum tipo, String comentario) {
        this.tipoAvaliacao = tipo;
        this.comentario = comentario;
    }

    public static void pegarFeedback(Paciente paciente) {
        System.out.println("\n=== LISTA DE FEEDBACKS ===");
        if (paciente.getFeedbacks().isEmpty()) {
            System.out.println("Nenhum feedback encontrado.");
            return;
        }

        int i = 1;
        for (Feedback feedback : paciente.getFeedbacks()) {
            System.out.println("Feedback " + i + ": " + feedback);
            i++;
        }
    }

    @Override
    public String toString() {
        return "Feedback: " + tipoAvaliacao + " | Comentário: " + comentario;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdPaciente() {
        return idPaciente;
    }

    public void setIdPaciente(int idPaciente) {
        this.idPaciente = idPaciente;
    }
}
