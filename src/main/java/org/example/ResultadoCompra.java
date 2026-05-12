package org.example;

public class ResultadoCompra {

    private final boolean sucesso;
    private final String mensagem;
    private final String notaFiscal;

    public ResultadoCompra(boolean sucesso, String mensagem, String notaFiscal) {
        this.sucesso     = sucesso;
        this.mensagem    = mensagem;
        this.notaFiscal  = notaFiscal;
    }

    public boolean isSucesso()      { return sucesso; }
    public String getMensagem()     { return mensagem; }
    public String getNotaFiscal()   { return notaFiscal; }
}