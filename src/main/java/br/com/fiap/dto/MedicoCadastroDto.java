package br.com.fiap.dto;

import br.com.fiap.enums.SexoEnum;

public class MedicoCadastroDto {
    private int id;
    private String nome;
    private String email;
    private String cpf;
    private String senha;
    private SexoEnum sexo;
    private String especializacao;

    public MedicoCadastroDto(){}
    public MedicoCadastroDto(String nome, String email, String cpf, String senha, SexoEnum sexo, String especializacao) {
        this.nome = nome;
        this.email = email;
        this.cpf = cpf;
        this.senha = senha;
        this.sexo = sexo;
        this.especializacao = especializacao;
    }

    public int getId() {return id;}

    public void setId(int id) {this.id = id;}

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public SexoEnum getSexo() {
        return sexo;
    }

    public void setSexo(SexoEnum sexo) {
        this.sexo = sexo;
    }

    public String getEspecializacao() {
        return especializacao;
    }

    public void setEspecializacao(String especializacao) {
        this.especializacao = especializacao;
    }
}
