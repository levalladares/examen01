package com.programacion.distribuida.clients;

import com.programacion.distribuida.dto.PrestamoDto;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import java.util.List;

@RegisterRestClient(configKey = "prestamos-api")
@Path("/prestamos")
public interface PrestamoRestClient {
    @GET
    @Path("/cliente/{id}")
    List<PrestamoDto> consultarPrestamos(@PathParam("id") Integer id);
}