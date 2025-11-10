package br.com.fiap.resource;

import br.com.fiap.dto.FeedbackCadastroDto;
import br.com.fiap.dto.FeedbackRequestDto;
import br.com.fiap.dto.FeedbackResponseDto;
import br.com.fiap.models.Feedback;
import br.com.fiap.service.FeedbackService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;
import java.util.stream.Collectors;
@ApplicationScoped
@Path("/feedback")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class FeedbackResource {
    @Inject
    FeedbackService service;

    @POST
    @Path("/paciente/{idPaciente}")
    public Response cadastrarFeedback(@PathParam("idPaciente") int idPaciente, FeedbackCadastroDto dto) {
        service.cadastrarFeedback(idPaciente, dto);

        return Response.status(Response.Status.CREATED).build();
    }

    //:)
    @GET
    @Path("/{idFeedback}")
    public Response buscarFeedback(@PathParam("idFeedback") int idFeedback) {
        Feedback feedback = service.buscarFeedback(idFeedback);

        if (feedback == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        FeedbackResponseDto dto = new FeedbackResponseDto(
                feedback.getId(),
                feedback.getTipoAvaliacao(),
                feedback.getComentario(),
                feedback.getIdPaciente()
        );

        return Response.ok(dto).build();
    }

    //:)
    @GET
    @Path("/paciente/{idPaciente}")
    public Response listarPorPaciente(@PathParam("idPaciente") int idPaciente) {
        List<Feedback> feedbacks = service.listarPorPaciente(idPaciente);

        List<FeedbackResponseDto> dtos = feedbacks.stream()
                .map(f -> new FeedbackResponseDto(
                        f.getId(),
                        f.getTipoAvaliacao(),
                        f.getComentario(),
                        f.getIdPaciente()
                )).collect(Collectors.toList());

        return Response.ok(dtos).build();
    }

    //:)
    @PUT
    @Path("/{idFeedback}")
    public Response atualizarFeedback(@PathParam("idFeedback") int idFeedback, FeedbackRequestDto dto) {
        boolean atualizado = service.atualizarFeedback(idFeedback, dto.getTipoAvaliacao(), dto.getComentario());

        if (!atualizado) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        return Response.ok().build();
    }

    //:)
    @DELETE
    @Path("/{idFeedback}")
    public Response deletarFeedback(@PathParam("idFeedback") int idFeedback) {
        boolean deletado = service.deletarFeedback(idFeedback);

        if (!deletado) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        return Response.noContent().build();
    }

    //:)
    @DELETE
    @Path("/paciente/{idPaciente}")
    public Response deletarFeedbacksPorPaciente(@PathParam("idPaciente") int idPaciente) {
        service.deletarFeedbacksPorPaciente(idPaciente);
        return Response.noContent().build();
    }
}
