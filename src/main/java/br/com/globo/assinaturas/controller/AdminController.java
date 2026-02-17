package br.com.globo.assinaturas.controller;

import br.com.globo.assinaturas.converter.AssinaturaConverter;
import br.com.globo.assinaturas.converter.UsuarioConverter;
import br.com.globo.assinaturas.domain.Assinatura;
import br.com.globo.assinaturas.domain.Usuario;
import br.com.globo.assinaturas.dto.AdminResponseDTO;
import br.com.globo.assinaturas.dto.AssinaturaResponseDTO;
import br.com.globo.assinaturas.dto.UsuarioResponseDTO;
import br.com.globo.assinaturas.security.UsuarioDetails;
import br.com.globo.assinaturas.service.AssinaturaService;
import br.com.globo.assinaturas.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@PreAuthorize("hasRole('ADMIN')")
@RestController
@RequestMapping("/admins")
@RequiredArgsConstructor
public class AdminController {

    private final UsuarioService usuarioService;
    private final UsuarioConverter usuarioConverter;
    private final AssinaturaService assinaturaService;
    private final AssinaturaConverter assinaturaConverter;

    @GetMapping
    public ResponseEntity<List<AdminResponseDTO>> buscar(@AuthenticationPrincipal UsuarioDetails usuarioDetails) {
        List<AdminResponseDTO> admins = new ArrayList<>();
        List<Usuario> usuarios = usuarioService.findAll();

        usuarios.stream().forEach(usuario -> {
            UsuarioResponseDTO usuarioResponseDTO = usuarioConverter.convertDomainToResponse(usuario);
            List<AssinaturaResponseDTO> assinaturaResponseDTOList = new ArrayList<>();
            List<Assinatura> assinaturas = assinaturaService.buscarAssinaturasPorUUID(usuario.getId());
            assinaturas.stream().forEach(assinatura -> {
                AssinaturaResponseDTO assinaturaResponseDTO = assinaturaConverter.convertDomainToResponse(assinatura);
                assinaturaResponseDTOList.add(assinaturaResponseDTO);
            });

            admins.add(new AdminResponseDTO(usuarioResponseDTO, assinaturaResponseDTOList));
        });

        return ResponseEntity.ok(admins);
    }
}
