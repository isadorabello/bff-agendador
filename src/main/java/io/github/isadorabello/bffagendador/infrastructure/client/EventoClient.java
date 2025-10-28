package io.github.isadorabello.bffagendador.infrastructure.client;

import io.github.isadorabello.bffagendador.business.dto.in.EventoRequestDTO;
import io.github.isadorabello.bffagendador.business.dto.out.EventoResponseDTO;
import io.github.isadorabello.bffagendador.infrastructure.enums.StatusEventoEnum;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@FeignClient(name = "evento", url = "${agendador-eventos.url}")
public interface EventoClient {

    @PostMapping
    EventoResponseDTO salvarEvento(@RequestHeader("Authorization") String token, @RequestBody EventoRequestDTO dto);

    @GetMapping("/all")
    List<EventoResponseDTO> buscarEventoPorPeriodo(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataInicial,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataFinal,
            @RequestHeader("Authorization") String token);

    @GetMapping
    List<EventoResponseDTO> buscarEventoPorEmail(@RequestHeader("Authorization") String token);


    @DeleteMapping
    void deletarEventoPorId(@RequestParam("id") String id, @RequestHeader("Authorization") String token);

    @PatchMapping
    EventoResponseDTO atualizarStatusEventoPorId(@RequestParam("id") String id, @RequestParam("status") StatusEventoEnum status, @RequestHeader("Authorization") String token);

    @PutMapping
    EventoResponseDTO atualizarEventoPorId(@RequestParam("id") String id, @RequestBody EventoRequestDTO dto, @RequestHeader("Authorization") String token);
}
