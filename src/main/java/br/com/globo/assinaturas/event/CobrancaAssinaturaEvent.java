package br.com.globo.assinaturas.event;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CobrancaAssinaturaEvent implements Serializable {

    private UUID assinaturaId;
    private UUID usuarioId;
    private String plano;
    private boolean isPagamentoOk;
}
