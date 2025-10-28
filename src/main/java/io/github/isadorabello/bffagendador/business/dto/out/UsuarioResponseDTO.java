package io.github.isadorabello.bffagendador.business.dto.out;

import java.util.List;

public record UsuarioResponseDTO(String nome, String email, String senha, List<EnderecoResponseDTO> enderecos, List<TelefoneResponseDTO> telefones) {
}
