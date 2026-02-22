package com.alura.literalura.exception;

public class ApiException extends LiteraluraException {
    
    public ApiException(String mensagem) {
        super(mensagem);
    }
    
    public ApiException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
