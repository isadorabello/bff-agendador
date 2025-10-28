package io.github.isadorabello.bffagendador.business.service;

import io.github.isadorabello.bffagendador.business.dto.EventoDTO;
import io.github.isadorabello.bffagendador.infrastructure.client.EventoClient;
import io.github.isadorabello.bffagendador.infrastructure.enums.StatusEventoEnum;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EventoService {

    private final EventoClient client;


    public EventoDTO salvarEvento(EventoDTO dto, String token){
        return client.salvarEvento(token, dto);
    }

    public List<EventoDTO> buscarEventoPorPeriodo(LocalDateTime dataInicial, LocalDateTime dataFinal, String token){
        return client.buscarEventoPorPeriodo(dataInicial, dataFinal, token);
    }

    public List<EventoDTO> buscarEventoPorEmail(String token){
        return client.buscarEventoPorEmail(token);
    }

    public void deletarEventoPorId(String id, String token){
        client.deletarEventoPorId(id, token);
    }

    public EventoDTO atualizarStatusEventoPorId(StatusEventoEnum status, String id, String token){
        return client.atualizarStatusEventoPorId(id, status, token);
    }

    public EventoDTO atualizarEventoPorId(EventoDTO dto, String id, String token){
        return client.atualizarEventoPorId(id, dto, token);
    }

}
