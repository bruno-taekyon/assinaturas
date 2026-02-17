package br.com.globo.assinaturas.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class AssinaturaJaExistenteException extends RuntimeException {

    private String mensagem;
}
