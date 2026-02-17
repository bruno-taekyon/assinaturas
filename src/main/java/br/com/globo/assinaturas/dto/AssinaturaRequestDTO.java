package br.com.globo.assinaturas.dto;

import br.com.globo.assinaturas.domain.Plano;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class AssinaturaRequestDTO implements Serializable {

    @NotNull(message = "O nome do plano é obrigatório")
    private Plano plano;
}
