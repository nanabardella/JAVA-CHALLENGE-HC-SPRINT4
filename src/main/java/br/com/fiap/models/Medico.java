package br.com.fiap.models;

import br.com.fiap.enums.SexoEnum;
import br.com.fiap.enums.TipoUsuarioEnum;

public class Medico extends Usuario {

    private String especializacao;

    public Medico() {
        this.tipoUsuario = TipoUsuarioEnum.MEDICO;
    }

    public Medico(int id, String nome) {
        this.id = id;
        this.nome = nome;
        this.tipoUsuario = TipoUsuarioEnum.MEDICO;
    }

    public Medico(String nome, String email, String cpf, String senha, SexoEnum sexo, String especializacao) {
        this.nome = nome;
        this.email = email;
        this.cpf = cpf;
        this.senha = senha;
        this.sexo = sexo;
        this.tipoUsuario = TipoUsuarioEnum.MEDICO;
        this.especializacao = especializacao;
    }

    public Medico(int id, String nome, String email, String cpf, String senha, SexoEnum sexo, String especializacao){
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.cpf = cpf;
        this.senha = senha;
        this.sexo = sexo;
        this.tipoUsuario = TipoUsuarioEnum.MEDICO;
        this.especializacao = especializacao;
    }

    public String getEspecializacao() {
        return especializacao;
    }

    public void setEspecializacao(String especializacao) {
        this.especializacao = especializacao;
    }

    public void atualizarMedico(String nome, String email, String senha, SexoEnum sexo, String especializacao) {
        if (nome != null && !nome.isBlank()) this.nome = nome;
        if (email != null && !email.isBlank()) this.email = email;
        if (senha != null && !senha.isBlank()) this.senha = senha;
        if (sexo != null) this.sexo = sexo;
        if (especializacao != null && !especializacao.isBlank()) this.especializacao = especializacao;
    }

    @Override
    public String apresentarDados() {
        return "Médico: " + nome +
                "\nEmail: " + email +
                "\nCPF: " + cpf +
                "\nSexo: " + sexo +
                "\nEspecialização: " + especializacao;
    }
}
