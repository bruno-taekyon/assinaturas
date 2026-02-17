package br.com.globo.assinaturas.event.producer;

import br.com.globo.assinaturas.config.RabbitConfig;
import br.com.globo.assinaturas.event.CobrancaAssinaturaEvent;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.amqp.rabbit.core.RabbitTemplate;

import java.util.UUID;

import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class RenovacaoProducerTest {

    @Mock
    private RabbitTemplate rabbitTemplate;

    @InjectMocks
    private RenovacaoProducer producer;

    @Test
    void deveEnviarEventoDeCobranca() {
        UUID assinaturaId = UUID.randomUUID();
        CobrancaAssinaturaEvent event = new CobrancaAssinaturaEvent();
        event.setAssinaturaId(assinaturaId);
        event.setPagamentoOk(true);

        producer.enviarEvento(event);

        verify(rabbitTemplate).convertAndSend(RabbitConfig.EXCHANGE, RabbitConfig.ROUTING_KEY, event);
    }
}
