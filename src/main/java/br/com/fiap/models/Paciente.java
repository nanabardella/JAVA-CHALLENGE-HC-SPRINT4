package br.com.fiap.models;

import br.com.fiap.enums.SexoEnum;
import br.com.fiap.enums.TipoUsuarioEnum;

import java.util.ArrayList;
import java.util.List;

public class Paciente extends Usuario {

    private List<Feedback> feedbacks = new ArrayList<>();

    public Paciente() {
        super();
        this.tipoUsuario = TipoUsuarioEnum.PACIENTE;
    }

    public Paciente(int id, String nome) {
        this.id = id;
        this.nome = nome;
        this.tipoUsuario = TipoUsuarioEnum.PACIENTE;
    }

    public Paciente(String nome, String email, String cpf, String senha, SexoEnum sexo) {
        super();
        this.nome = nome;
        this.email = email;
        this.cpf = cpf;
        this.senha = senha;
        this.sexo = sexo;
        this.tipoUsuario = TipoUsuarioEnum.PACIENTE;
    }

    public void cadastrarFeedback(Feedback feedback) {
        this.feedbacks.add(feedback);
    }

    public void mostrarDadosFeedback() {
        if (feedbacks.isEmpty()) {
            System.out.println("Nenhum feedback realizado.");
        } else {
            System.out.println("=== SEUS FEEDBACKS REALIZADOS ===");
            for (Feedback feedback : feedbacks) {
                System.out.println("- Nota: " + feedback.getTipoAvaliacao() +
                        " | Descrição: " + feedback.getComentario());
            }
        }
    }

    public void cadastrarPaciente(String nome, String email, String senha, String cpf) {
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.cpf = cpf;
    }

    public void alterarCliente(String nome, String senha, String email) {
        if (nome != null && !nome.isBlank()) this.nome = nome;
        if (senha != null && !senha.isBlank()) this.senha = senha;
        if (email != null && !email.isBlank()) this.email = email;
    }

    public String apresentarDados() {
        return "Paciente: " + getNome() +
                "\nCPF: " + getCpf() +
                "\nEmail: " + getEmail();
    }

    public void deletarFeedback(Feedback feedback) {
        feedbacks.remove(feedback);
    }

    public List<Feedback> getFeedbacks() {
        return feedbacks;
    }

    public void setFeedbacks(List<Feedback> feedbacks) {
        this.feedbacks = feedbacks;
    }
}
