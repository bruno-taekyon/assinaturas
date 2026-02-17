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
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AdminControllerTest {

    @Mock
    private UsuarioService usuarioService;

    @Mock
    private AssinaturaService assinaturaService;

    @Mock
    private UsuarioConverter usuarioConverter;

    @Mock
    private AssinaturaConverter assinaturaConverter;

    @InjectMocks
    private AdminController controller;

    private Usuario usuario;
    private Assinatura assinatura;

    @BeforeEach
    void setup() {
        usuario = new Usuario();
        usuario.setId(UUID.randomUUID());
        usuario.setNome("Bruno");
        usuario.setEmail("bruno@gmail.com");

        assinatura = new Assinatura();
        assinatura.setId(UUID.randomUUID());
    }

    @Test
    void deveBuscarUsuariosEAssinaturas() {
        when(usuarioService.findAll()).thenReturn(Collections.singletonList(usuario));
        when(usuarioConverter.convertDomainToResponse(usuario)).thenReturn(new UsuarioResponseDTO(usuario.getNome(), usuario.getEmail(), "ADMIN", LocalDateTime.now()));
        when(assinaturaService.buscarAssinaturasPorUUID(usuario.getId())).thenReturn(Collections.singletonList(assinatura));
        when(assinaturaConverter.convertDomainToResponse(assinatura)).thenReturn(new AssinaturaResponseDTO(assinatura.getPlano(), assinatura.getDataInicio(), assinatura.getDataExpiracao(), assinatura.getStatus()));

        UsuarioDetails usuarioDetails = mock(UsuarioDetails.class);

        ResponseEntity<List<AdminResponseDTO>> response = controller.buscar(usuarioDetails);

        assertNotNull(response);
        assertEquals(1, response.getBody().size());

        AdminResponseDTO dto = response.getBody().get(0);
        assertEquals("Bruno", dto.getUsuario().getNome());
        assertEquals("bruno@gmail.com", dto.getUsuario().getEmail());
        assertEquals(1, dto.getAssinaturas().size());

        verify(usuarioService).findAll();
        verify(usuarioConverter).convertDomainToResponse(usuario);
        verify(assinaturaService).buscarAssinaturasPorUUID(usuario.getId());
        verify(assinaturaConverter).convertDomainToResponse(assinatura);
    }
}
