package io.github.isadorabello.bffagendador.business.dto.in;

import java.util.List;

public record UsuarioRequestDTO(String nome, String email, String senha, List<EnderecoRequestDTO> enderecos, List<TelefoneRequestDTO> telefones) {
}
