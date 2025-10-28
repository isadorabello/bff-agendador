package io.github.isadorabello.bffagendador.infrastructure.client;

import io.github.isadorabello.bffagendador.business.dto.EnderecoDTO;
import io.github.isadorabello.bffagendador.business.dto.TelefoneDTO;
import io.github.isadorabello.bffagendador.business.dto.UsuarioDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "usuario", url = "${usuario.url}")
public interface UsuarioClient {

    @GetMapping
    UsuarioDTO buscaUsuarioPorEmail(@RequestParam("email") String email,
                                    @RequestHeader("Authorization") String token);

    @PostMapping
    UsuarioDTO salvaUsuario(@RequestBody UsuarioDTO dto);

    @PostMapping("/login")
    String login(@RequestBody UsuarioDTO usuarioDTO) ;

    @DeleteMapping("/{email}")
    void deletaUsuarioPorEmail(@PathVariable String email,
                               @RequestHeader("Authorization") String token);

    @PutMapping
    UsuarioDTO atualizarUsuario (@RequestHeader("Authorization") String token, @RequestBody UsuarioDTO dto);

    @PutMapping("/telefone")
    TelefoneDTO atualizarTelefone (@RequestParam("id") Long id, @RequestBody TelefoneDTO dto,
                                   @RequestHeader("Authorization") String token);

    @PutMapping("/endereco")
    EnderecoDTO atualizarEndereco (@RequestParam("id") Long id, @RequestBody EnderecoDTO dto,
                                   @RequestHeader("Authorization") String token);

    @PostMapping("/endereco")
    EnderecoDTO salvaEndereco(@RequestHeader("Authorization") String token, @RequestBody EnderecoDTO dto);


    @PostMapping("/telefone")
    TelefoneDTO salvaTelefone(@RequestHeader("Authorization") String token, @RequestBody TelefoneDTO dto);

}
