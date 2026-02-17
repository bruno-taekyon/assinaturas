package br.com.globo.assinaturas.event.producer;

import br.com.globo.assinaturas.config.RabbitConfig;
import br.com.globo.assinaturas.event.CobrancaAssinaturaEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class RenovacaoProducer {

    private final RabbitTemplate rabbitTemplate;

    public void enviarEvento(CobrancaAssinaturaEvent event) {
        rabbitTemplate.convertAndSend(RabbitConfig.EXCHANGE, RabbitConfig.ROUTING_KEY, event);
        log.info("Evento de cobrança enviado {}", event.getAssinaturaId());
    }
}

