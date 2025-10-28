package io.github.isadorabello.bffagendador.business.service;

import io.github.isadorabello.bffagendador.business.dto.EnderecoDTO;
import io.github.isadorabello.bffagendador.business.dto.TelefoneDTO;
import io.github.isadorabello.bffagendador.business.dto.UsuarioDTO;
import io.github.isadorabello.bffagendador.infrastructure.client.UsuarioClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioClient client;

    public UsuarioDTO salvaUsuario (UsuarioDTO dto){
        return client.salvaUsuario(dto);
    }

    public UsuarioDTO buscarUsuarioPorEmail (String email, String token){
        return client.buscaUsuarioPorEmail(email, token);
    }

    public void deletarUsuarioPorEmail(String email, String token){
        client.deletaUsuarioPorEmail(email, token);
    }


    public String autenticarUsuario(UsuarioDTO usuarioDTO) {
        return client.login(usuarioDTO);
    }

    public UsuarioDTO atualizaUsuario(String token, UsuarioDTO dto){
        return client.atualizarUsuario(token, dto);
    }

    public EnderecoDTO atualizarEndereco (Long id, EnderecoDTO dto, String token){
        return  client.atualizarEndereco(id, dto, token);
    }

    public TelefoneDTO atualizarTelefone (Long id, TelefoneDTO dto, String token){
        return  client.atualizarTelefone(id, dto, token);
    }

    public TelefoneDTO salvarTelefone(String token, TelefoneDTO dto){
        return client.salvaTelefone(token, dto);
    }

    public EnderecoDTO salvarEndereco(String token, EnderecoDTO dto){
        return client.salvaEndereco(token, dto);
    }
}
