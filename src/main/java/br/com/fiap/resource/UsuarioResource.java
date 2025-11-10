package br.com.fiap.resource;

import br.com.fiap.dto.UsuarioCadastroDto;
import br.com.fiap.dto.UsuarioRequestDto;
import br.com.fiap.dto.UsuarioResponseDto;
import br.com.fiap.models.Usuario;
import br.com.fiap.service.UsuarioService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;
import java.util.stream.Collectors;
@ApplicationScoped
@Path("/usuario")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class UsuarioResource {
    @Inject
    UsuarioService service;

    private UsuarioResponseDto toDTO(Usuario u) {
        return new UsuarioResponseDto(
                u.getId(),
                u.getNome(),
                u.getCelular(),
                u.getEmail(),
                u.getCpf(),
                u.getTipoUsuario(),
                u.getSexo()
        );
    }

    private Usuario toEntity(UsuarioRequestDto dto) {
        Usuario u = new Usuario() {
            @Override
            public String apresentarDados() {
                return "";
            }
        };
        u.setNome(dto.getNome());
        u.setCelular(dto.getCelular());
        u.setEmail(dto.getEmail());
        u.setCpf(dto.getCpf());
        u.setSenha(dto.getSenha());
        u.setTipoUsuario(dto.getTipoUsuario());
        u.setSexo(dto.getSexo());
        return u;
    }

    //:)
    @POST
    public Response cadastrarUsuario(UsuarioCadastroDto dto) {
        Usuario usuario = dto.toEntity(dto);

        if (!service.cadastrarUsuario(usuario)) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Usuário inválido ou CPF já cadastrado.")
                    .build();
        }

        return Response.status(Response.Status.CREATED).entity(toDTO(usuario)).build();
    }

    //:)
    @GET
    public Response listarUsuarios() {
        List<UsuarioResponseDto> lista = service.listarUsuarios()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());

        return Response.ok(lista).build();
    }

    //:)
    @GET
    @Path("/{idUsuario}")
    public Response buscarUsuario(@PathParam("idUsuario") int idUsuario) {
        Usuario u = service.buscarUsuario(idUsuario);

        if (u == null) {
            return Response.status(Response.Status.NOT_FOUND).entity("Usuário não encontrado.").build();
        }

        return Response.ok(toDTO(u)).build();
    }

    //:)
    @PUT
    @Path("/{idUsuario}")
    public Response atualizarUsuario(@PathParam("idUsuario") int idUsuario, UsuarioRequestDto dto) {
        Usuario usuario = toEntity(dto);
        usuario.setId(idUsuario);

        if (!service.atualizarUsuario(idUsuario, usuario)) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Usuário não encontrado ou dados inválidos.")
                    .build();
        }

        return Response.ok(toDTO(usuario)).build();
    }

    //:)
    @DELETE
    @Path("/{idUsuario}")
    public Response deletarUsuario(@PathParam("idUsuario") int idUsuario) {
        if (!service.deletarUsuario(idUsuario)) {
            return Response.status(Response.Status.NOT_FOUND).entity("Usuário não encontrado.").build();
        }

        return Response.noContent().build();
    }
}
