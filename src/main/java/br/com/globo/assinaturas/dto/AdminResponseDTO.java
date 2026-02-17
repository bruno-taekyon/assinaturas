package br.com.globo.assinaturas.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class AdminResponseDTO implements Serializable {

    private UsuarioResponseDTO usuario;
    private List<AssinaturaResponseDTO> assinaturas;
}
