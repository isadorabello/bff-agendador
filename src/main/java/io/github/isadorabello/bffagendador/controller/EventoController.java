package io.github.isadorabello.bffagendador.controller;

import io.github.isadorabello.bffagendador.business.dto.in.EventoRequestDTO;
import io.github.isadorabello.bffagendador.business.dto.out.EventoResponseDTO;
import io.github.isadorabello.bffagendador.business.service.EventoService;
import io.github.isadorabello.bffagendador.infrastructure.enums.StatusEventoEnum;
import io.github.isadorabello.bffagendador.infrastructure.security.SecurityConfig;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/eventos")
@RequiredArgsConstructor
@Tag(name = "Eventos", description = "Cadastra eventos de usuários")
@SecurityRequirement(name = SecurityConfig.SECURITY_SCHEME)
public class EventoController {

    private final EventoService service;

    @PostMapping
    @Operation(summary = "Salva eventos de Usuários", description = "Cria um novo evento")
    @ApiResponse(responseCode = "200", description = "Evento salvo com sucesso")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    public ResponseEntity<EventoResponseDTO> salvarEvento(@RequestHeader(name = "Authorization", required = false) String token, @RequestBody EventoRequestDTO dto){
        return ResponseEntity.ok(service.salvarEvento(dto, token));
    }

    @GetMapping("/all")
    @Operation(summary = "Busca eventos por Período", description = "Busca eventos cadastrados por período")
    @ApiResponse(responseCode = "200", description = "Eventos encontradas")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    @ApiResponse(responseCode = "401", description = "Usuário não autorizado")
    public ResponseEntity<List<EventoResponseDTO>> buscarEventoPorPeriodo(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataInicial,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataFinal,
            @RequestHeader(name = "Authorization", required = false) String token){
        return ResponseEntity.ok(service.buscarEventoPorPeriodo(dataInicial, dataFinal, token));
    }

    @GetMapping
    @Operation(summary = "Busca lista de eventos por email de usuário",
            description = "Busca eventos cadastrados por usuário")
    @ApiResponse(responseCode = "200", description = "Eventos encontrados")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    @ApiResponse(responseCode = "403", description = "Email não encontrado")
    @ApiResponse(responseCode = "401", description = "Usuário não autorizado")
    public ResponseEntity<List<EventoResponseDTO>> buscarEventoPorEmail(@RequestHeader(name = "Authorization", required = false) String token){
        return ResponseEntity.ok(service.buscarEventoPorEmail(token));
    }

    @DeleteMapping
    @Operation(summary = "Deleta eventos por Id", description = "Deleta eventos cadastrados por ID")
    @ApiResponse(responseCode = "200", description = "Eventos deletados")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    @ApiResponse(responseCode = "403", description = "Evento id não encontrado")
    @ApiResponse(responseCode = "401", description = "Usuário não autorizado")
    public ResponseEntity<Void> deletarEventoPorId(@RequestParam("id") String id,
                                                   @RequestHeader(name = "Authorization", required = false) String token){
        service.deletarEventoPorId(id, token);
        return ResponseEntity.ok().build();
    }

    @PatchMapping
    @Operation(summary = "Altera status do Evento", description = "Altera status dos Eventos cadastrados")
    @ApiResponse(responseCode = "200", description = "Status do Evento alterado")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    @ApiResponse(responseCode = "403", description = "Evento id não encontrado")
    @ApiResponse(responseCode = "401", description = "Usuário não autorizado")
    public ResponseEntity<EventoResponseDTO> atualizarStatusEventoPorId(@RequestParam("id") String id,
                                                                        @RequestParam("status") StatusEventoEnum status,
                                                                        @RequestHeader(name = "Authorization", required = false) String token){
        return ResponseEntity.ok(service.atualizarStatusEventoPorId(status, id, token));
    }

    @PutMapping
    @Operation(summary = "Altera dados de eventos", description = "Altera dados dos eventos cadastrados")
    @ApiResponse(responseCode = "200", description = "Eventos alterados")
    @ApiResponse(responseCode = "500", description = "Erro de servidor")
    @ApiResponse(responseCode = "403", description = "Evento id não encontrado")
    @ApiResponse(responseCode = "401", description = "Usuário não autorizado")
    public ResponseEntity<EventoResponseDTO> atualizarEventoPorId(@RequestParam("id") String id,
                                                                  @RequestBody EventoRequestDTO dto,
                                                                  @RequestHeader(name = "Authorization", required = false) String token){
        return ResponseEntity.ok(service.atualizarEventoPorId(dto, id, token));
    }

}
