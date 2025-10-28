package io.github.isadorabello.bffagendador.infrastructure.client;

import io.github.isadorabello.bffagendador.business.dto.out.EventoResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "Notificacao", url = "${notificacao.url}")
public interface EmailClient {

    @PostMapping
        void enviarEmail(@RequestBody EventoResponseDTO dto);
}
