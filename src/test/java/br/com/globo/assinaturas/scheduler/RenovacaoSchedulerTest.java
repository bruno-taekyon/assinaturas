package br.com.globo.assinaturas.scheduler;

import br.com.globo.assinaturas.domain.Assinatura;
import br.com.globo.assinaturas.domain.Plano;
import br.com.globo.assinaturas.domain.StatusAssinatura;
import br.com.globo.assinaturas.domain.Usuario;
import br.com.globo.assinaturas.event.CobrancaAssinaturaEvent;
import br.com.globo.assinaturas.event.producer.RenovacaoProducer;
import br.com.globo.assinaturas.repository.AssinaturaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class RenovacaoSchedulerTest {

    private AssinaturaRepository repository;
    private RenovacaoProducer pagamentoProducer;
    private RenovacaoScheduler scheduler;

    @BeforeEach
    void setup() {
        repository = mock(AssinaturaRepository.class);
        pagamentoProducer = mock(RenovacaoProducer.class);
        scheduler = new RenovacaoScheduler(repository, pagamentoProducer);
    }

    @Test
    void deveEnviarEventosParaAssinaturasAtivas() {
        Usuario usuario = new Usuario();
        usuario.setId(UUID.randomUUID());
        usuario.setNome("Bruno");

        Assinatura assinatura1 = new Assinatura();
        assinatura1.setId(UUID.randomUUID());
        assinatura1.setUsuario(usuario);
        assinatura1.setPlano(Plano.BASICO);
        assinatura1.setStatus(StatusAssinatura.ATIVA);
        assinatura1.setDataExpiracao(LocalDate.now());

        Assinatura assinatura2 = new Assinatura();
        assinatura2.setId(UUID.randomUUID());
        assinatura2.setUsuario(usuario);
        assinatura2.setPlano(Plano.PREMIUM);
        assinatura2.setStatus(StatusAssinatura.ATIVA);
        assinatura2.setDataExpiracao(LocalDate.now());

        when(repository.buscarAssinaturaAtivaParaRenovacao(any())).thenReturn(List.of(assinatura1, assinatura2));

        scheduler.executar();

        ArgumentCaptor<CobrancaAssinaturaEvent> captor = ArgumentCaptor.forClass(CobrancaAssinaturaEvent.class);
        verify(pagamentoProducer, times(2)).enviarEvento(captor.capture());

        List<CobrancaAssinaturaEvent> eventosEnviados = captor.getAllValues();
        assertEquals(assinatura1.getId(), eventosEnviados.get(0).getAssinaturaId());
        assertEquals(assinatura2.getId(), eventosEnviados.get(1).getAssinaturaId());
    }
}
