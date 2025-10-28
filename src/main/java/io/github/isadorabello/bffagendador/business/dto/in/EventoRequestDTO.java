package io.github.isadorabello.bffagendador.business.dto.in;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.github.isadorabello.bffagendador.infrastructure.enums.StatusEventoEnum;

import java.time.LocalDateTime;

public record EventoRequestDTO(String titulo,
                               String descricao,
                               int maxParticipantes,
                               @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm:ss")
                               LocalDateTime dataEvento,
                               String localizacao,
                               String linkChamada) {
}
