package br.com.globo.assinaturas.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;

@AllArgsConstructor
@Getter
public enum Plano {

    BASICO(new BigDecimal("19.90")),
    PREMIUM(new BigDecimal("39.90")),
    FAMILIA(new BigDecimal("59.90"));

    private final BigDecimal valor;
}
