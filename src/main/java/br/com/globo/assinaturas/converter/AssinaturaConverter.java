package br.com.globo.assinaturas.converter;

import br.com.globo.assinaturas.domain.Assinatura;
import br.com.globo.assinaturas.dto.AssinaturaResponseDTO;
import org.springframework.stereotype.Component;

@Component
public class AssinaturaConverter {

    public AssinaturaResponseDTO convertDomainToResponse(Assinatura assinatura) {
        AssinaturaResponseDTO assinaturaResponseDTO = new AssinaturaResponseDTO();
        assinaturaResponseDTO.setDataInicio(assinatura.getDataInicio());
        assinaturaResponseDTO.setDataExpiracao(assinatura.getDataExpiracao());
        assinaturaResponseDTO.setPlano(assinatura.getPlano());
        assinaturaResponseDTO.setStatus(assinatura.getStatus());
        return assinaturaResponseDTO;
    }
}
