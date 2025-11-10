package br.com.fiap.dto;

import br.com.fiap.enums.SexoEnum;

public class PacienteResponseDto {

    private int id;
    private String nome;
    private String email;
    private String cpf;
    private SexoEnum sexo;


    public PacienteResponseDto(int id, String nome, String email, String cpf, SexoEnum sexo) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.cpf = cpf;
        this.sexo = sexo;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public SexoEnum getSexo() { return sexo; }
    public void setSexo(SexoEnum sexo) { this.sexo = sexo; }

}
