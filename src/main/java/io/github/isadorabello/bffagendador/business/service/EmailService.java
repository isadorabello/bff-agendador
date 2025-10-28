package io.github.isadorabello.bffagendador.business.service;

import io.github.isadorabello.bffagendador.business.dto.in.EventoRequestDTO;
import io.github.isadorabello.bffagendador.business.dto.out.EventoResponseDTO;
import io.github.isadorabello.bffagendador.infrastructure.client.EmailClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final EmailClient client;

    public void enviarEmail(EventoResponseDTO dto){
        client.enviarEmail(dto);
    }

}
