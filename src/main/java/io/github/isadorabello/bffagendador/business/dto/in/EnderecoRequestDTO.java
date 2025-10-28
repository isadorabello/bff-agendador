package io.github.isadorabello.bffagendador.business.dto.in;

public record EnderecoRequestDTO(String rua, Long numero, String complemento, String cidade, String estado, String cep) {
}
