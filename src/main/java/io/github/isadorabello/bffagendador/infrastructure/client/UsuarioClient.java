package io.github.isadorabello.bffagendador.infrastructure.client;

import io.github.isadorabello.bffagendador.business.dto.in.EnderecoRequestDTO;
import io.github.isadorabello.bffagendador.business.dto.in.LoginRequestDTO;
import io.github.isadorabello.bffagendador.business.dto.in.TelefoneRequestDTO;
import io.github.isadorabello.bffagendador.business.dto.in.UsuarioRequestDTO;
import io.github.isadorabello.bffagendador.business.dto.out.EnderecoResponseDTO;
import io.github.isadorabello.bffagendador.business.dto.out.TelefoneResponseDTO;
import io.github.isadorabello.bffagendador.business.dto.out.UsuarioResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "usuario", url = "${usuario.url}")
public interface UsuarioClient {

    @GetMapping
    UsuarioResponseDTO buscaUsuarioPorEmail(@RequestParam("email") String email,
                                            @RequestHeader("Authorization") String token);

    @PostMapping
    UsuarioResponseDTO salvaUsuario(@RequestBody UsuarioRequestDTO dto);

    @PostMapping("/login")
    String login(@RequestBody LoginRequestDTO usuarioDTO) ;

    @DeleteMapping("/{email}")
    void deletaUsuarioPorEmail(@PathVariable String email,
                               @RequestHeader("Authorization") String token);

    @PutMapping
    UsuarioResponseDTO atualizarUsuario (@RequestHeader("Authorization") String token, @RequestBody UsuarioRequestDTO dto);

    @PutMapping("/telefone")
    TelefoneResponseDTO atualizarTelefone (@RequestParam("id") Long id, @RequestBody TelefoneRequestDTO dto,
                                           @RequestHeader("Authorization") String token);

    @PutMapping("/endereco")
    EnderecoResponseDTO atualizarEndereco (@RequestParam("id") Long id, @RequestBody EnderecoRequestDTO dto,
                                           @RequestHeader("Authorization") String token);

    @PostMapping("/endereco")
    EnderecoResponseDTO salvaEndereco(@RequestHeader("Authorization") String token, @RequestBody EnderecoRequestDTO dto);


    @PostMapping("/telefone")
    TelefoneResponseDTO salvaTelefone(@RequestHeader("Authorization") String token, @RequestBody TelefoneRequestDTO dto);

}
