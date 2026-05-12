package org.example;

public class ServicoNotaFiscal {

    private String ultimaNotaEmitida = null;
    private int contadorNotas = 0;

    public String emitirNota(String produto, int quantidade, double valor) {
        contadorNotas++;
        String nota = String.format("NF-%04d | %s x%d | R$ %.2f", contadorNotas, produto, quantidade, valor);
        ultimaNotaEmitida = nota;
        return nota;
    }

    public String getUltimaNotaEmitida() { return ultimaNotaEmitida; }
    public int getTotalNotasEmitidas()   { return contadorNotas; }
    public boolean notaEmitida()         { return ultimaNotaEmitida != null; }
}