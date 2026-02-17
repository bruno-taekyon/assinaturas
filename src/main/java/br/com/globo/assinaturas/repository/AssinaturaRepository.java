package br.com.globo.assinaturas.repository;


import br.com.globo.assinaturas.domain.Assinatura;
import br.com.globo.assinaturas.domain.StatusAssinatura;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface AssinaturaRepository extends JpaRepository<Assinatura, UUID> {

    Optional<Assinatura> findTop1ByUsuarioIdOrderByDataExpiracaoDescStatusAsc(UUID usuarioId);
    Optional<Assinatura> findByUsuarioIdAndStatus(UUID usuarioId, StatusAssinatura status);
    List<Assinatura> findByUsuarioId(UUID usuarioId);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
       SELECT a FROM Assinatura a WHERE a.status = 'ATIVA' AND a.dataExpiracao <= :hoje
       """)
    List<Assinatura> buscarAssinaturaAtivaParaRenovacao(LocalDate hoje);
}
