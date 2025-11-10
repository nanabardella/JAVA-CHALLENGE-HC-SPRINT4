package br.com.fiap.dto;

import br.com.fiap.enums.SexoEnum;
import br.com.fiap.enums.TipoUsuarioEnum;
import br.com.fiap.models.Usuario;

public class UsuarioCadastroDto {
    private int id;
    private String nome;
    private String celular;
    private String email;
    private String cpf;
    private String senha;
    private TipoUsuarioEnum tipoUsuario;
    private SexoEnum sexo;

    public Usuario toEntity(UsuarioCadastroDto dto) {
        Usuario u = new Usuario() {
            @Override
            public String apresentarDados() {
                return "";
            }
        };
        u.setId(dto.getId());
        u.setNome(dto.getNome());
        u.setCelular(dto.getCelular());
        u.setEmail(dto.getEmail());
        u.setCpf(dto.getCpf());
        u.setSenha(dto.getSenha());
        u.setTipoUsuario(dto.getTipoUsuario());
        u.setSexo(dto.getSexo());
        return u;
    }

    public UsuarioCadastroDto() {}

    public UsuarioCadastroDto(String nome, String celular, String email, String cpf, String senha,
                             TipoUsuarioEnum tipoUsuario, SexoEnum sexo) {
        this.nome = nome;
        this.celular = celular;
        this.email = email;
        this.cpf = cpf;
        this.senha = senha;
        this.tipoUsuario = tipoUsuario;
        this.sexo = sexo;
    }

    public int getId() {return id;}
    public void setId(int id) {this.id = id;}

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
}
