package br.com.globo.assinaturas.event.consumer;

import br.com.globo.assinaturas.config.RabbitConfig;
import br.com.globo.assinaturas.domain.Assinatura;
import br.com.globo.assinaturas.domain.StatusAssinatura;
import br.com.globo.assinaturas.event.CobrancaAssinaturaEvent;
import br.com.globo.assinaturas.repository.AssinaturaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
@RequiredArgsConstructor
@Slf4j
public class RenovacaoConsumer {

    private final AssinaturaRepository repository;

    @RabbitListener(queues = RabbitConfig.QUEUE)
    public void consumir(CobrancaAssinaturaEvent event) {
        Assinatura assinatura = repository.findById(event.getAssinaturaId()).orElseThrow();

        try {
            if (event.isPagamentoOk()) {

                assinatura.setTentativasFalha(0);
                assinatura.setDataInicio(LocalDate.now());
                assinatura.setDataExpiracao(LocalDate.now().plusMonths(1));
                repository.save(assinatura);

                log.info("Pagamento Ok, assinatura renovada {}", assinatura.getId());

            } else {
                registrarFalha(assinatura);
            }

        } catch (Exception e) {
            registrarFalha(assinatura);
        }
    }

    private void registrarFalha(Assinatura assinatura) {

        assinatura.setTentativasFalha(assinatura.getTentativasFalha() + 1);

        log.warn("Falha na cobrança {}", assinatura.getId());

        if (assinatura.getTentativasFalha() >= 3) {
            assinatura.setStatus(StatusAssinatura.SUSPENSA);
            log.error("Assinatura suspensa {}", assinatura.getId());
        }
        repository.save(assinatura);
    }
}
