package io.github.isadorabello.bffagendador.business.service;

import io.github.isadorabello.bffagendador.business.dto.in.EnderecoRequestDTO;
import io.github.isadorabello.bffagendador.business.dto.in.LoginRequestDTO;
import io.github.isadorabello.bffagendador.business.dto.in.TelefoneRequestDTO;
import io.github.isadorabello.bffagendador.business.dto.in.UsuarioRequestDTO;
import io.github.isadorabello.bffagendador.business.dto.out.EnderecoResponseDTO;
import io.github.isadorabello.bffagendador.business.dto.out.TelefoneResponseDTO;
import io.github.isadorabello.bffagendador.business.dto.out.UsuarioResponseDTO;
import io.github.isadorabello.bffagendador.infrastructure.client.UsuarioClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioClient client;

    public UsuarioResponseDTO salvaUsuario (UsuarioRequestDTO dto){
        return client.salvaUsuario(dto);
    }

    public UsuarioResponseDTO buscarUsuarioPorEmail (String email, String token){
        return client.buscaUsuarioPorEmail(email, token);
    }

    public void deletarUsuarioPorEmail(String email, String token){
        client.deletaUsuarioPorEmail(email, token);
    }


    public String autenticarUsuario(LoginRequestDTO usuarioDTO) {
        return client.login(usuarioDTO);
    }

    public UsuarioResponseDTO atualizaUsuario(String token, UsuarioRequestDTO dto){
        return client.atualizarUsuario(token, dto);
    }

    public EnderecoResponseDTO atualizarEndereco (Long id, EnderecoRequestDTO dto, String token){
        return  client.atualizarEndereco(id, dto, token);
    }

    public TelefoneResponseDTO atualizarTelefone (Long id, TelefoneRequestDTO dto, String token){
        return  client.atualizarTelefone(id, dto, token);
    }

    public TelefoneResponseDTO salvarTelefone(String token, TelefoneRequestDTO dto){
        return client.salvaTelefone(token, dto);
    }

    public EnderecoResponseDTO salvarEndereco(String token, EnderecoRequestDTO dto){
        return client.salvaEndereco(token, dto);
    }
}
