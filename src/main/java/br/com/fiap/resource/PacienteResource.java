package br.com.fiap.resource;

import br.com.fiap.dto.PacienteCadastroDto;
import br.com.fiap.dto.PacienteRequestDto;
import br.com.fiap.dto.PacienteResponseDto;
import br.com.fiap.models.Paciente;
import br.com.fiap.service.PacienteService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;
import java.util.stream.Collectors;
@ApplicationScoped
@Path("/pacientes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PacienteResource {
    @Inject
    PacienteService pacienteService;

    private PacienteResponseDto toResponseDto(Paciente paciente) {
        if (paciente == null) return null;
        return new PacienteResponseDto(
                paciente.getId(),
                paciente.getNome(),
                paciente.getEmail(),
                paciente.getCpf(),
                paciente.getSexo()
        );
    }

    //:)
    @POST
    public Response cadastrarPaciente(PacienteCadastroDto dto) {
        Paciente paciente = new Paciente();
        paciente.setId(dto.getId());
        paciente.setNome(dto.getNome());
        paciente.setEmail(dto.getEmail());
        paciente.setCpf(dto.getCpf());
        paciente.setSenha(dto.getSenha());
        paciente.setSexo(dto.getSexo());


        pacienteService.cadastrarPaciente(paciente);
        return Response.status(Response.Status.CREATED).entity(toResponseDto(paciente)).build();
    }

    //:)
    @GET
    public Response listarPacientes() {
        List<PacienteResponseDto> listaDto = pacienteService.listarTodosPacientes()
                .stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
        return Response.ok(listaDto).build();
    }

    //:)
    @GET
    @Path("/{id}")
    public Response buscarPaciente(@PathParam("id") int id) {
        Paciente paciente = pacienteService.buscarPacientePorId(id);
        if (paciente != null) return Response.ok(toResponseDto(paciente)).build();
        return Response.status(Response.Status.NOT_FOUND).entity("Paciente não encontrado").build();
    }

    //:)
    @PUT
    @Path("/{id}")
    public Response atualizarPaciente(@PathParam("id") int id, PacienteRequestDto dto) {
        Paciente paciente = new Paciente();
        paciente.setId(id);
        paciente.setNome(dto.getNome());
        paciente.setEmail(dto.getEmail());
        paciente.setCpf(dto.getCpf());
        paciente.setSenha(dto.getSenha());
        paciente.setSexo(dto.getSexo());

        pacienteService.atualizarPaciente(paciente);
        return Response.ok(toResponseDto(paciente)).build();
    }

    //:)
    @DELETE
    @Path("/{id}")
    public Response deletarPaciente(@PathParam("id") int id) {
        pacienteService.deletarPaciente(id);
        return Response.noContent().build();
    }
}
