package br.com.fiap.dto;

import br.com.fiap.enums.SexoEnum;

public class PacienteCadastroDto {
    private int id;
    private String nome;
    private String email;
    private String cpf;
    private String senha;
    private SexoEnum sexo;
    private Integer idAgenda;

    public PacienteCadastroDto() {}

    public PacienteCadastroDto(String nome, String email, String cpf, String senha, SexoEnum sexo, Integer idAgenda) {
        this.nome = nome;
        this.email = email;
        this.cpf = cpf;
        this.senha = senha;
        this.sexo = sexo;
        this.idAgenda = idAgenda;
    }

    public int getId() {return id;}
    public void setId(int id) {this.id = id;}

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }

    public SexoEnum getSexo() { return sexo; }
    public void setSexo(SexoEnum sexo) { this.sexo = sexo; }

    public Integer getIdAgenda() { return idAgenda; }
    public void setIdAgenda(Integer idAgenda) { this.idAgenda = idAgenda; }
}
