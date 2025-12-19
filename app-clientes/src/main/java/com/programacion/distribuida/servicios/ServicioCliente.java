package com.programacion.distribuida.servicios;

import com.programacion.distribuida.clients.PrestamoRestClient;
import com.programacion.distribuida.db.Cliente;
import com.programacion.distribuida.dto.ClienteDto;
import com.programacion.distribuida.dto.PrestamoDto;
import com.programacion.distribuida.repo.ClienteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.WebApplicationException;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.modelmapper.ModelMapper;

import java.math.BigDecimal;
import java.util.List;

@ApplicationScoped
public class ServicioCliente {
    @Inject
    private ClienteRepository clienteRepository;

    @Inject
    @RestClient  // <--- Esto es vital para el examen (conecta con app-prestamos)
    PrestamoRestClient prestamoProxy;

    @Inject
    ModelMapper modelMapper;

    public ClienteDto consultarDeudaPorCedula(String cedula) {

        Cliente cliente = clienteRepository.find("cedula", cedula).firstResult();

        if (cliente == null) {
            throw new WebApplicationException("Cliente no encontrado", 404);
        }

        ClienteDto responseDto = modelMapper.map(cliente, ClienteDto.class);

        List<PrestamoDto> listaPrestamos = prestamoProxy.consultarPrestamos(cliente.getId());

        BigDecimal total = BigDecimal.ZERO;
        if (listaPrestamos != null) {
            total = listaPrestamos.stream()
                    .map(PrestamoDto::getMontoTotal)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
        }

        responseDto.setMontoTotal(total);
        responseDto.setDetallePrestamos(listaPrestamos);
        return responseDto;
    }


    public List<ClienteDto> findAll() {
        return clienteRepository.streamAll()
                .map(c -> modelMapper.map(c, ClienteDto.class))
                .toList();
    }

}
