package br.com.globo.assinaturas.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class UsuarioJaExistenteException extends RuntimeException {

    private String mensagem;
}
