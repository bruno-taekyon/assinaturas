package br.com.globo.assinaturas.service;

import br.com.globo.assinaturas.domain.Assinatura;
import br.com.globo.assinaturas.domain.Plano;
import br.com.globo.assinaturas.domain.StatusAssinatura;
import br.com.globo.assinaturas.domain.Usuario;
import br.com.globo.assinaturas.exception.AssinaturaJaExistenteException;
import br.com.globo.assinaturas.exception.AssinaturaNaoExistenteException;
import br.com.globo.assinaturas.repository.AssinaturaRepository;
import br.com.globo.assinaturas.repository.UsuarioRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class AssinaturaService {

    private final AssinaturaRepository repository;
    private final UsuarioRepository usuarioRepository;

    public static final String USUARIO_JA_POSSUI_ASSINATURA_ATIVA = "Usuário já possui assinatura ativa";
    public static final String USUARIO_NAO_POSSUI_ASSINATURA_ATIVA = "Usuário não possui assinatura ativa";

    @Transactional
    public Assinatura criarAssinatura(UUID usuarioId, Plano plano) {
        Optional<Assinatura> assinaturaOptional = repository.findTop1ByUsuarioIdOrderByDataExpiracaoDescStatusAsc(usuarioId);

        if (assinaturaOptional.isPresent()) {
            Assinatura assinatura = assinaturaOptional.get();
            boolean isAssinaturaAindaEmVigencia = assinatura.getDataExpiracao().isAfter(LocalDate.now()) || assinatura.getDataExpiracao().isEqual(LocalDate.now());
            if(assinatura.getStatus() == StatusAssinatura.ATIVA || (assinatura.getStatus() == StatusAssinatura.CANCELADA && isAssinaturaAindaEmVigencia)) {
                throw new AssinaturaJaExistenteException(USUARIO_JA_POSSUI_ASSINATURA_ATIVA);
            }
        }

        Usuario usuario = usuarioRepository.findById(usuarioId).orElseThrow();

        log.info("Criando assinatura usuario={}, plano={}", usuario.getNome(), plano);

        Assinatura assinatura = new Assinatura();
        assinatura.setUsuario(usuario);
        assinatura.setPlano(plano);
        assinatura.setStatus(StatusAssinatura.ATIVA);
        assinatura.setDataInicio(LocalDate.now());
        assinatura.setDataExpiracao(LocalDate.now().plusMonths(1));
        assinatura.setTentativasFalha(0);

        return repository.save(assinatura);
    }

    @Transactional
    @CacheEvict(value = "assinaturas", key = "#usuarioId")
    public void cancelarAssinatura(UUID usuarioId) {
        log.info("Cancelando assinatura usuarioId={}", usuarioId);

        Optional<Assinatura> assinaturaOptional = repository.findByUsuarioIdAndStatus(usuarioId, StatusAssinatura.ATIVA);
        if(assinaturaOptional.isPresent()) {
            Assinatura assinatura = assinaturaOptional.get();
            assinatura.setStatus(StatusAssinatura.CANCELADA);
            repository.save(assinatura);
        }
    }

    @Cacheable(value = "assinaturas", key = "#usuarioId")
    public Assinatura buscarAssinaturaAtivaPorUUID(UUID usuarioId){
        Optional<Assinatura> assinaturaOptional = repository.findTop1ByUsuarioIdOrderByDataExpiracaoDescStatusAsc(usuarioId);

        log.info("Buscando assinatura ativa usuarioId={}", usuarioId);

        if (assinaturaOptional.isEmpty()) {
            throw new AssinaturaNaoExistenteException(USUARIO_NAO_POSSUI_ASSINATURA_ATIVA);
        }

        Assinatura assinatura = assinaturaOptional.get();
        if(assinatura.getStatus() == StatusAssinatura.ATIVA) {
            return assinatura;
        }

        boolean isAssinaturaAindaEmVigencia = assinatura.getDataExpiracao().isAfter(LocalDate.now()) || assinatura.getDataExpiracao().isEqual(LocalDate.now());
        if(assinatura.getStatus() == StatusAssinatura.CANCELADA && isAssinaturaAindaEmVigencia) {
            return assinatura;
        }

        throw new AssinaturaNaoExistenteException(USUARIO_NAO_POSSUI_ASSINATURA_ATIVA);
    }

    public List<Assinatura> buscarAssinaturasPorUUID(UUID usuarioId){
        return repository.findByUsuarioId(usuarioId);
    }
}
