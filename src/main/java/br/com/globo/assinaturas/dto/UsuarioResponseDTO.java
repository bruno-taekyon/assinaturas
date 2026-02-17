package br.com.globo.assinaturas.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class UsuarioResponseDTO implements Serializable {

    private String nome;
    private String email;
    private String role;
    private LocalDateTime dataCriacao;
}
