package br.com.globo.assinaturas.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.io.Serializable;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class UsuarioRequestDTO implements Serializable {

    @NotNull(message = "O campo nome é obrigatório")
    private String nome;
    @NotNull(message = "O campo email é obrigatório")
    @Email(message = "O email deve ser válido")
    private String email;
    @NotNull(message = "O campo senha é obrigatório")
    private String senha;
}
