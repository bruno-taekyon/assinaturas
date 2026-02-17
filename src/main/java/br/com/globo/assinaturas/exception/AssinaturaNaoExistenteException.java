package br.com.globo.assinaturas.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class AssinaturaNaoExistenteException extends RuntimeException {

    private String mensagem;
}
