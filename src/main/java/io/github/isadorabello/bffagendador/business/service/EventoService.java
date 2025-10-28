package io.github.isadorabello.bffagendador.business.service;

import io.github.isadorabello.bffagendador.business.dto.in.EventoRequestDTO;
import io.github.isadorabello.bffagendador.business.dto.out.EventoResponseDTO;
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


    public EventoResponseDTO salvarEvento(EventoRequestDTO dto, String token){
        return client.salvarEvento(token, dto);
    }

    public List<EventoResponseDTO> buscarEventoPorPeriodo(LocalDateTime dataInicial, LocalDateTime dataFinal, String token){
        return client.buscarEventoPorPeriodo(dataInicial, dataFinal, token);
    }

    public List<EventoResponseDTO> buscarEventoPorEmail(String token){
        return client.buscarEventoPorEmail(token);
    }

    public void deletarEventoPorId(String id, String token){
        client.deletarEventoPorId(id, token);
    }

    public EventoResponseDTO atualizarStatusEventoPorId(StatusEventoEnum status, String id, String token){
        return client.atualizarStatusEventoPorId(id, status, token);
    }

    public EventoResponseDTO atualizarEventoPorId(EventoRequestDTO dto, String id, String token){
        return client.atualizarEventoPorId(id, dto, token);
    }

}
