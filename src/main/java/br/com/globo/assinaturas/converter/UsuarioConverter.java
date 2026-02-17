package br.com.globo.assinaturas.converter;

import br.com.globo.assinaturas.domain.Usuario;
import br.com.globo.assinaturas.dto.UsuarioResponseDTO;
import org.springframework.stereotype.Component;

@Component
public class UsuarioConverter {

    public UsuarioResponseDTO convertDomainToResponse(Usuario usuario) {
        UsuarioResponseDTO usuarioResponseDTO = new UsuarioResponseDTO();
        usuarioResponseDTO.setNome(usuario.getNome());
        usuarioResponseDTO.setEmail(usuario.getEmail());
        usuarioResponseDTO.setDataCriacao(usuario.getDataCriacao());
        usuarioResponseDTO.setRole(usuario.getRole().name());
        return usuarioResponseDTO;
    }
}
