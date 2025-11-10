package br.com.fiap.models;

import br.com.fiap.enums.SexoEnum;
import br.com.fiap.enums.TipoUsuarioEnum;

public abstract class Usuario {

    protected int id;
    protected String nome;
    protected String celular;
    protected String email;
    protected String cpf;
    protected String senha;
    protected TipoUsuarioEnum tipoUsuario;
    protected SexoEnum sexo;

    public abstract String apresentarDados();

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCelular() { return celular; }
    public void setCelular(String celular) { this.celular = celular; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }

    public TipoUsuarioEnum getTipoUsuario() { return tipoUsuario; }
    public void setTipoUsuario(TipoUsuarioEnum tipoUsuario) { this.tipoUsuario = tipoUsuario; }

    public SexoEnum getSexo() { return sexo; }
    public void setSexo(SexoEnum sexo) { this.sexo = sexo; }

    protected void cadastrarUsuario(String nome, String email, String cpf, String senha, SexoEnum sexo) {
        this.nome = nome;
        this.email = email;
        this.cpf = cpf;
        this.senha = senha;
        this.sexo = sexo;
    }

    public void atualizarUsuario(String nome, String email, String senha, SexoEnum sexo) {
        if (nome != null && !nome.isBlank()) this.nome = nome;
        if (email != null && !email.isBlank()) this.email = email;
        if (senha != null && !senha.isBlank()) this.senha = senha;
        if (sexo != null) this.sexo = sexo;
    }

}
