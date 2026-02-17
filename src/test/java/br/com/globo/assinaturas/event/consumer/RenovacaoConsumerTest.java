package br.com.globo.assinaturas.event.consumer;


import br.com.globo.assinaturas.domain.Assinatura;
import br.com.globo.assinaturas.domain.StatusAssinatura;
import br.com.globo.assinaturas.event.CobrancaAssinaturaEvent;
import br.com.globo.assinaturas.repository.AssinaturaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RenovacaoConsumerTest {

    @Mock
    private AssinaturaRepository repository;

    @InjectMocks
    private RenovacaoConsumer consumer;

    private Assinatura assinatura;
    private UUID assinaturaId;

    @BeforeEach
    void setup() {
        assinaturaId = UUID.randomUUID();
        assinatura = new Assinatura();
        assinatura.setId(assinaturaId);
        assinatura.setStatus(StatusAssinatura.ATIVA);
        assinatura.setTentativasFalha(0);
    }

    @Test
    void deveRenovarAssinaturaQuandoPagamentoOk() {
        CobrancaAssinaturaEvent event = new CobrancaAssinaturaEvent();
        event.setAssinaturaId(assinaturaId);
        event.setPagamentoOk(true);

        when(repository.findById(assinaturaId)).thenReturn(Optional.of(assinatura));
        when(repository.save(any())).thenAnswer(i -> i.getArguments()[0]);

        consumer.consumir(event);

        assertEquals(0, assinatura.getTentativasFalha());
        assertEquals(StatusAssinatura.ATIVA, assinatura.getStatus());
        assertEquals(LocalDate.now(), assinatura.getDataInicio());
        assertEquals(LocalDate.now().plusMonths(1), assinatura.getDataExpiracao());

        verify(repository).save(assinatura);
    }

    @Test
    void deveRegistrarFalhaQuandoPagamentoNaoOk() {
        CobrancaAssinaturaEvent event = new CobrancaAssinaturaEvent();
        event.setAssinaturaId(assinaturaId);
        event.setPagamentoOk(false);

        when(repository.findById(assinaturaId)).thenReturn(Optional.of(assinatura));
        when(repository.save(any())).thenAnswer(i -> i.getArguments()[0]);

        consumer.consumir(event);

        assertEquals(1, assinatura.getTentativasFalha());
        assertEquals(StatusAssinatura.ATIVA, assinatura.getStatus());

        verify(repository).save(assinatura);
    }

    @Test
    void deveSuspenderAssinaturaAposTresFalhas() {
        assinatura.setTentativasFalha(2);

        CobrancaAssinaturaEvent event = new CobrancaAssinaturaEvent();
        event.setAssinaturaId(assinaturaId);
        event.setPagamentoOk(false);

        when(repository.findById(assinaturaId)).thenReturn(Optional.of(assinatura));
        when(repository.save(any())).thenAnswer(i -> i.getArguments()[0]);

        consumer.consumir(event);

        assertEquals(3, assinatura.getTentativasFalha());
        assertEquals(StatusAssinatura.SUSPENSA, assinatura.getStatus());

        verify(repository).save(assinatura);
    }
}
