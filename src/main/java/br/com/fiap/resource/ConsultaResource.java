package br.com.fiap.resource;

import br.com.fiap.dto.ConsultaDto;
import br.com.fiap.dto.ConsultaResponseDto;
import br.com.fiap.models.Consulta;
import br.com.fiap.service.ConsultaService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;
@ApplicationScoped
@Path("/consulta")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ConsultaResource {
    @Inject
    ConsultaService service;

    //:)
    @POST
    public Response cadastrarConsulta(Consulta consulta) {
        boolean cadastrada = service.cadastrarConsulta(consulta);

        if (!cadastrada) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Consulta inválida ou data passada.")
                    .build();
        }

        return Response.status(Response.Status.CREATED).build();
    }

    //:)
    @GET
    public Response listarConsultas() {
        List<ConsultaResponseDto> consultas = service.listarConsultas();
        return Response.ok(consultas).build();
    }

    //:)
    @GET
    @Path("/{idConsulta}")
    public Response buscarConsulta(@PathParam("idConsulta") int idConsulta) {
        ConsultaResponseDto consulta = service.buscarConsulta(idConsulta);

        if (consulta == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        return Response.ok(consulta).build();
    }

    //:)
    @PUT
    @Path("/{idConsulta}")
    public Response atualizarConsulta(@PathParam("idConsulta") int idConsulta, ConsultaDto consulta) {
        service.atualizarConsulta(idConsulta, consulta);

        return Response.ok().build();
    }

    //:)
    @DELETE
    @Path("/{idConsulta}")
    public Response deletarConsulta(@PathParam("idConsulta") int idConsulta) {
        boolean deletada = service.deletarConsulta(idConsulta);

        if (!deletada) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        return Response.noContent().build();
    }
}
