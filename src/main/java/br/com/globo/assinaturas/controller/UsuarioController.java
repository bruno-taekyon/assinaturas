package br.com.globo.assinaturas.controller;

import br.com.globo.assinaturas.converter.UsuarioConverter;
import br.com.globo.assinaturas.domain.Usuario;
import br.com.globo.assinaturas.dto.UsuarioRequestDTO;
import br.com.globo.assinaturas.dto.UsuarioResponseDTO;
import br.com.globo.assinaturas.service.UsuarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService service;
    private final UsuarioConverter usuarioConverter;

    @PostMapping
    public ResponseEntity<UsuarioResponseDTO> criar(@RequestBody @Valid UsuarioRequestDTO dto) {
        Usuario usuario = service.criarUsuario(dto.getNome(), dto.getEmail(), dto.getSenha());
        return ResponseEntity.ok(usuarioConverter.convertDomainToResponse(usuario));
    }
}
