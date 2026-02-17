package br.com.globo.assinaturas.scheduler;

import br.com.globo.assinaturas.domain.Assinatura;
import br.com.globo.assinaturas.event.CobrancaAssinaturaEvent;
import br.com.globo.assinaturas.event.producer.RenovacaoProducer;
import br.com.globo.assinaturas.repository.AssinaturaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class RenovacaoScheduler {

    private final AssinaturaRepository repository;
    private final RenovacaoProducer pagamentoProducer;

    @Transactional
    @Scheduled(cron = "0 */50 * * * *") // a cada 50 minutos
    // @Scheduled(cron = "0 0 2 * * *") // 2h da manhã
    public void executar() {
        List<Assinatura> assinaturas = repository.buscarAssinaturaAtivaParaRenovacao(LocalDate.now());

        log.info("Processando {} assinaturas", assinaturas.size());

        boolean isPagamentoOk = false;

        for (Assinatura assinatura : assinaturas) {
            CobrancaAssinaturaEvent event = new CobrancaAssinaturaEvent(assinatura.getId(), assinatura.getUsuario().getId(), assinatura.getPlano().name(), isPagamentoOk);
            pagamentoProducer.enviarEvento(event);
        }
    }
}

