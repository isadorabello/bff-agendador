package io.github.isadorabello.bffagendador.business.dto.out;

public record EnderecoResponseDTO(Long id, String rua, Long numero, String complemento, String cidade, String estado, String cep) {
}
