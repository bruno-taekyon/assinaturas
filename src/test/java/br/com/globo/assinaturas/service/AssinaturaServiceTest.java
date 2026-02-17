package br.com.globo.assinaturas.service;

import br.com.globo.assinaturas.domain.Assinatura;
import br.com.globo.assinaturas.domain.Plano;
import br.com.globo.assinaturas.domain.StatusAssinatura;
import br.com.globo.assinaturas.domain.Usuario;
import br.com.globo.assinaturas.exception.AssinaturaJaExistenteException;
import br.com.globo.assinaturas.exception.AssinaturaNaoExistenteException;
import br.com.globo.assinaturas.repository.AssinaturaRepository;
import br.com.globo.assinaturas.repository.UsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AssinaturaServiceTest {

    @Mock
    private AssinaturaRepository repository;

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private AssinaturaService service;

    private UUID usuarioId;
    private Usuario usuario;

    @BeforeEach
    void setup() {
        usuarioId = UUID.randomUUID();
        usuario = new Usuario();
        usuario.setId(usuarioId);
        usuario.setNome("Bruno");
    }

    @Test
    void deveCriarAssinaturaNova() {
        when(repository.findTop1ByUsuarioIdOrderByDataExpiracaoDescStatusAsc(usuarioId))
                .thenReturn(Optional.empty());
        when(usuarioRepository.findById(usuarioId)).thenReturn(Optional.of(usuario));
        when(repository.save(any())).thenAnswer(i -> i.getArguments()[0]);

        Assinatura assinatura = service.criarAssinatura(usuarioId, Plano.BASICO);

        assertEquals(usuario, assinatura.getUsuario());
        assertEquals(Plano.BASICO, assinatura.getPlano());
        assertEquals(StatusAssinatura.ATIVA, assinatura.getStatus());
        assertEquals(0, assinatura.getTentativasFalha());
        assertEquals(LocalDate.now(), assinatura.getDataInicio());
        assertEquals(LocalDate.now().plusMonths(1), assinatura.getDataExpiracao());
    }

    @Test
    void deveLancarExcecaoQuandoJaExisteAssinaturaAtiva() {
        Assinatura ativa = new Assinatura();
        ativa.setStatus(StatusAssinatura.ATIVA);
        ativa.setDataExpiracao(LocalDate.now().plusDays(1));

        when(repository.findTop1ByUsuarioIdOrderByDataExpiracaoDescStatusAsc(usuarioId))
                .thenReturn(Optional.of(ativa));

        assertThrows(AssinaturaJaExistenteException.class,
                () -> service.criarAssinatura(usuarioId, Plano.BASICO));
    }

    @Test
    void deveCancelarAssinaturaAtiva() {
        Assinatura assinatura = new Assinatura();
        assinatura.setStatus(StatusAssinatura.ATIVA);

        when(repository.findByUsuarioIdAndStatus(usuarioId, StatusAssinatura.ATIVA))
                .thenReturn(Optional.of(assinatura));
        when(repository.save(any())).thenAnswer(i -> i.getArguments()[0]);

        service.cancelarAssinatura(usuarioId);

        assertEquals(StatusAssinatura.CANCELADA, assinatura.getStatus());
        verify(repository).save(assinatura);
    }

    @Test
    void deveBuscarAssinaturaAtiva() {
        Assinatura assinatura = new Assinatura();
        assinatura.setStatus(StatusAssinatura.ATIVA);
        assinatura.setDataExpiracao(LocalDate.now().plusDays(1));

        when(repository.findTop1ByUsuarioIdOrderByDataExpiracaoDescStatusAsc(usuarioId))
                .thenReturn(Optional.of(assinatura));

        Assinatura result = service.buscarAssinaturaAtivaPorUUID(usuarioId);

        assertEquals(assinatura, result);
    }

    @Test
    void deveBuscarAssinaturaCanceladaAindaVigente() {
        Assinatura assinatura = new Assinatura();
        assinatura.setStatus(StatusAssinatura.CANCELADA);
        assinatura.setDataExpiracao(LocalDate.now().plusDays(1));

        when(repository.findTop1ByUsuarioIdOrderByDataExpiracaoDescStatusAsc(usuarioId))
                .thenReturn(Optional.of(assinatura));

        Assinatura result = service.buscarAssinaturaAtivaPorUUID(usuarioId);

        assertEquals(assinatura, result);
    }

    @Test
    void deveLancarExcecaoSeNaoExistirAssinatura() {
        when(repository.findTop1ByUsuarioIdOrderByDataExpiracaoDescStatusAsc(usuarioId))
                .thenReturn(Optional.empty());

        assertThrows(AssinaturaNaoExistenteException.class,
                () -> service.buscarAssinaturaAtivaPorUUID(usuarioId));
    }

    @Test
    void deveBuscarTodasAssinaturasDoUsuario() {
        Assinatura a1 = new Assinatura();
        Assinatura a2 = new Assinatura();
        List<Assinatura> lista = Arrays.asList(a1, a2);

        when(repository.findByUsuarioId(usuarioId)).thenReturn(lista);

        List<Assinatura> result = service.buscarAssinaturasPorUUID(usuarioId);

        assertEquals(2, result.size());
        assertTrue(result.contains(a1));
        assertTrue(result.contains(a2));
    }
}
