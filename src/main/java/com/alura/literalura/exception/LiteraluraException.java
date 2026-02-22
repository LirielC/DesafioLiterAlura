package com.alura.literalura.exception;

public class LiteraluraException extends RuntimeException {
    
    public LiteraluraException(String mensagem) {
        super(mensagem);
    }
    
    public LiteraluraException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
