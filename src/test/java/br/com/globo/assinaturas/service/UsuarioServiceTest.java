package br.com.globo.assinaturas.service;

import br.com.globo.assinaturas.domain.Role;
import br.com.globo.assinaturas.domain.Usuario;
import br.com.globo.assinaturas.exception.UsuarioJaExistenteException;
import br.com.globo.assinaturas.repository.UsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {

    @Mock
    private UsuarioRepository repository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UsuarioService service;

    private Usuario usuario;

    @BeforeEach
    void setup() {
        usuario = new Usuario();
        usuario.setNome("Bruno");
        usuario.setEmail("bruno@gmail.com");
        usuario.setSenha("senha123");
        usuario.setRole(Role.ROLE_USER);
        usuario.setDataCriacao(LocalDateTime.now());
    }

    @Test
    void deveCriarUsuarioNovo() {
        when(repository.findByEmail(usuario.getEmail())).thenReturn(Optional.empty());
        when(passwordEncoder.encode(usuario.getSenha())).thenReturn("senhaCodificada");
        when(repository.save(any())).thenAnswer(i -> i.getArguments()[0]);

        Usuario criado = service.criarUsuario(usuario.getNome(), usuario.getEmail(), usuario.getSenha());

        assertEquals(usuario.getNome(), criado.getNome());
        assertEquals(usuario.getEmail(), criado.getEmail());
        assertEquals(Role.ROLE_USER, criado.getRole());
        assertEquals("senhaCodificada", criado.getSenha());

        verify(repository).save(any());
    }

    @Test
    void deveLancarExcecaoQuandoEmailJaExiste() {
        when(repository.findByEmail(usuario.getEmail())).thenReturn(Optional.of(usuario));

        assertThrows(UsuarioJaExistenteException.class,
                () -> service.criarUsuario(usuario.getNome(), usuario.getEmail(), usuario.getSenha()));
    }

    @Test
    void deveRetornarTodosUsuarios() {
        Usuario outro = new Usuario();
        outro.setNome("Ana");
        List<Usuario> lista = Arrays.asList(usuario, outro);

        when(repository.findAll()).thenReturn(lista);

        List<Usuario> result = service.findAll();

        assertEquals(2, result.size());
        assertTrue(result.contains(usuario));
        assertTrue(result.contains(outro));
    }
}
