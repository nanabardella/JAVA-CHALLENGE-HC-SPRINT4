package br.com.fiap.resource;

import br.com.fiap.dto.MedicoCadastroDto;
import br.com.fiap.dto.MedicoRequestDto;
import br.com.fiap.dto.MedicoResponseDto;
import br.com.fiap.models.Medico;
import br.com.fiap.service.MedicoService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;
import java.util.stream.Collectors;
@ApplicationScoped
@Path("/medicos")
public class MedicoResource {
    @Inject
    MedicoService service;

    //:)
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response cadastrarMedico(MedicoCadastroDto request) {

        Medico medico = new Medico(
                request.getId(),
                request.getNome(),
                request.getEmail(),
                request.getCpf(),
                request.getSenha(),
                request.getSexo(),
                request.getEspecializacao()
        );

        service.cadastrarMedico(medico);

        MedicoResponseDto response = new MedicoResponseDto(
                medico.getId(),
                medico.getNome(),
                medico.getEmail(),
                medico.getCpf(),
                medico.getSexo(),
                medico.getEspecializacao()
        );

        return Response.status(Response.Status.CREATED).entity(response).build();
    }

    //:)
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response listarMedicos() {
        List<Medico> medicos = service.listarMedicos();

        List<MedicoResponseDto> response = medicos.stream()
                .map(m -> new MedicoResponseDto(
                        m.getId(),
                        m.getNome(),
                        m.getEmail(),
                        m.getCpf(),
                        m.getSexo(),
                        m.getEspecializacao()
                ))
                .collect(Collectors.toList());

        return Response.ok(response).build();
    }

    //:)
    @GET
    @Path("/{idMedico}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response buscarMedico(@PathParam("idMedico") int idMedico) {
        Medico medico = service.buscarMedico(idMedico);
        if (medico == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        MedicoResponseDto response = new MedicoResponseDto(
                medico.getId(),
                medico.getNome(),
                medico.getEmail(),
                medico.getCpf(),
                medico.getSexo(),
                medico.getEspecializacao()
        );

        return Response.ok(response).build();
    }

    //:)
    @PUT
    @Path("/{idMedico}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response atualizarMedico(@PathParam("idMedico") int idMedico, MedicoRequestDto request) {
        Medico existente = service.buscarMedico(idMedico);
        if (existente == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        existente.atualizarMedico(
                request.getNome(),
                request.getEmail(),
                request.getSenha(),
                request.getSexo(),
                request.getEspecializacao()
        );

        service.atualizarMedico(existente);

        MedicoResponseDto response = new MedicoResponseDto(
                existente.getId(),
                existente.getNome(),
                existente.getEmail(),
                existente.getCpf(),
                existente.getSexo(),
                existente.getEspecializacao()
        );

        return Response.ok(response).build();
    }

    //:)
    @DELETE
    @Path("/{idMedico}")
    public Response deletarMedico(@PathParam("idMedico") int idMedico) {
        Medico medico = service.buscarMedico(idMedico);
        if (medico == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        service.deletarMedico(idMedico);
        return Response.noContent().build();
    }
}
