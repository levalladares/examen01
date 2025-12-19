package com.programacion.distribuida.rest;

import com.programacion.distribuida.db.Prestamo;
import com.programacion.distribuida.repo.PrestamoRepository;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

import java.util.List;

public class PrestamosRest {
    @Inject
    PrestamoRepository prestamoRepository;

    @GET
    @Path("/cliente/{id}")
    public List<Prestamo> buscarPorClienteId(@PathParam("id") Integer id) {
        return prestamoRepository.list("clienteId", id);
    }
}
