package org.example;

public class ServicoEntrega {

    private String ultimoPedidoAgendado = null;
    private String enderecoEntrega = null;
    private int prazoEstimadoDias = 0;

    public void agendarEntrega(String produto, String endereco, int prazo) {
        if (endereco == null || endereco.isBlank())
            throw new IllegalArgumentException("Endereco de entrega invalido");
        this.ultimoPedidoAgendado = produto;
        this.enderecoEntrega      = endereco;
        this.prazoEstimadoDias    = prazo;
    }

    public String getUltimoPedidoAgendado() { return ultimoPedidoAgendado; }
    public String getEnderecoEntrega()      { return enderecoEntrega; }
    public int getPrazoEstimadoDias()       { return prazoEstimadoDias; }
    public boolean isEntregaAgendada()      { return ultimoPedidoAgendado != null; }
}