package io.github.isadorabello.bffagendador.infrastructure.client;

import io.github.isadorabello.bffagendador.business.dto.EventoDTO;
import io.github.isadorabello.bffagendador.infrastructure.enums.StatusEventoEnum;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@FeignClient(name = "evento", url = "${agendador-eventos.url}")
public interface EventoClient {

    @PostMapping
    EventoDTO salvarEvento(@RequestHeader("Authorization") String token, @RequestBody EventoDTO dto);

    @GetMapping("/all")
    List<EventoDTO> buscarEventoPorPeriodo(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataInicial,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataFinal,
            @RequestHeader("Authorization") String token);

    @GetMapping
    List<EventoDTO> buscarEventoPorEmail(@RequestHeader("Authorization") String token);


    @DeleteMapping
    void deletarEventoPorId(@RequestParam("id") String id, @RequestHeader("Authorization") String token);

    @PatchMapping
    EventoDTO atualizarStatusEventoPorId(@RequestParam("id") String id, @RequestParam("status") StatusEventoEnum status, @RequestHeader("Authorization") String token);

    @PutMapping
    EventoDTO atualizarEventoPorId(@RequestParam("id") String id, @RequestBody EventoDTO dto, @RequestHeader("Authorization") String token);
}
