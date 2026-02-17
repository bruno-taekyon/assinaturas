package br.com.globo.assinaturas.domain;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Assinatura implements Serializable {

    @Id
    @GeneratedValue
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    @Enumerated(EnumType.STRING)
    private Plano plano;

    private LocalDate dataInicio;
    private LocalDate dataExpiracao;

    @Enumerated(EnumType.STRING)
    private StatusAssinatura status;

    private int tentativasFalha;
}
