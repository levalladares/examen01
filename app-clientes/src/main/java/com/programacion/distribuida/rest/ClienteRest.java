package com.programacion.distribuida.rest;

import com.programacion.distribuida.dto.ClienteDto;
import com.programacion.distribuida.servicios.ServicioCliente;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/clientes")
@ApplicationScoped
@Transactional
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ClienteRest {
    @Inject
    ServicioCliente servicioCliente; // Inyectamos tu lógica inteligente

    @GET
    @Path("/{cedula}")
    public Response consultarCliente(@PathParam("cedula") String cedula) {
        try {
            ClienteDto respuesta = servicioCliente.consultarDeudaPorCedula(cedula);
            return Response.ok(respuesta).build();
        } catch (Exception e) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(e.getMessage())
                    .build();
        }
    }
}
