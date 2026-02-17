package br.com.globo.assinaturas.controller;

import br.com.globo.assinaturas.converter.AssinaturaConverter;
import br.com.globo.assinaturas.domain.Assinatura;
import br.com.globo.assinaturas.dto.AssinaturaRequestDTO;
import br.com.globo.assinaturas.dto.AssinaturaResponseDTO;
import br.com.globo.assinaturas.security.UsuarioDetails;
import br.com.globo.assinaturas.service.AssinaturaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@PreAuthorize("hasRole('USER')")
@RestController
@RequestMapping("/assinaturas")
@RequiredArgsConstructor
public class AssinaturaController {

    private final AssinaturaService service;
    private final AssinaturaConverter assinaturaConverter;

    @PostMapping
    public ResponseEntity<AssinaturaResponseDTO> criar(@AuthenticationPrincipal UsuarioDetails usuarioDetails, @RequestBody @Valid  AssinaturaRequestDTO dto) {
        Assinatura assinatura = service.criarAssinatura(usuarioDetails.getId(), dto.getPlano());
        return ResponseEntity.ok(assinaturaConverter.convertDomainToResponse(assinatura));
    }

    @PatchMapping
    public ResponseEntity<Void> cancelar(@AuthenticationPrincipal UsuarioDetails usuarioDetails) {
        service.cancelarAssinatura(usuarioDetails.getId());
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<AssinaturaResponseDTO> buscar(@AuthenticationPrincipal UsuarioDetails usuarioDetails) {
        Assinatura assinatura = service.buscarAssinaturaAtivaPorUUID(usuarioDetails.getId());
        return ResponseEntity.ok(assinaturaConverter.convertDomainToResponse(assinatura));
    }
}
