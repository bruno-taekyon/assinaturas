package br.com.globo.assinaturas.controller;

import br.com.globo.assinaturas.converter.UsuarioConverter;
import br.com.globo.assinaturas.domain.Usuario;
import br.com.globo.assinaturas.dto.UsuarioRequestDTO;
import br.com.globo.assinaturas.dto.UsuarioResponseDTO;
import br.com.globo.assinaturas.service.UsuarioService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UsuarioControllerTest {

    @Mock
    private UsuarioService usuarioService;

    @Mock
    private UsuarioConverter usuarioConverter;

    @InjectMocks
    private UsuarioController usuarioController;

    private Usuario usuario;
    private UsuarioRequestDTO requestDTO;
    private UsuarioResponseDTO responseDTO;

    @BeforeEach
    void setup() {
        usuario = new Usuario();
        usuario.setId(java.util.UUID.randomUUID());
        usuario.setNome("Bruno");
        usuario.setEmail("bruno@gmail.com");

        requestDTO = new UsuarioRequestDTO();
        requestDTO.setNome("Bruno");
        requestDTO.setEmail("bruno@gmail.com");
        requestDTO.setSenha("admin123");

        responseDTO = new UsuarioResponseDTO("Bruno", "bruno@gmail.com", "USER", LocalDateTime.now());
    }

    @Test
    void deveCriarUsuario() {
        when(usuarioService.criarUsuario(requestDTO.getNome(), requestDTO.getEmail(), requestDTO.getSenha())) .thenReturn(usuario);
        when(usuarioConverter.convertDomainToResponse(usuario)).thenReturn(responseDTO);

        ResponseEntity<UsuarioResponseDTO> response = usuarioController.criar(requestDTO);

        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
        assertEquals("Bruno", response.getBody().getNome());
        assertEquals("bruno@gmail.com", response.getBody().getEmail());

        verify(usuarioService).criarUsuario(requestDTO.getNome(), requestDTO.getEmail(), requestDTO.getSenha());
        verify(usuarioConverter).convertDomainToResponse(usuario);
    }
}
