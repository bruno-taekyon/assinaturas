package br.com.globo.assinaturas.dto;

import br.com.globo.assinaturas.domain.Plano;
import br.com.globo.assinaturas.domain.StatusAssinatura;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class AssinaturaResponseDTO implements Serializable {

    private Plano plano;
    private LocalDate dataInicio;
    private LocalDate dataExpiracao;
    private StatusAssinatura status;
}
