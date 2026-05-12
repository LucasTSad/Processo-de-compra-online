package org.example;

public class FacadeCompraOnline {

    private final ServicoEstoque    estoque;
    private final ServicoPagamento  pagamento;
    private final ServicoEntrega    entrega;
    private final ServicoNotaFiscal notaFiscal;

    public FacadeCompraOnline(ServicoEstoque estoque,
                              ServicoPagamento pagamento,
                              ServicoEntrega entrega,
                              ServicoNotaFiscal notaFiscal) {
        this.estoque    = estoque;
        this.pagamento  = pagamento;
        this.entrega    = entrega;
        this.notaFiscal = notaFiscal;
    }

    public ResultadoCompra realizarCompra(String produto, int quantidade,
                                          double valorTotal, String endereco) {
        // 1. Verificar estoque
        if (!estoque.verificarDisponibilidade(produto, quantidade)) {
            return new ResultadoCompra(false, "Produto indisponivel em estoque", null);
        }

        // 2. Processar pagamento
        if (!pagamento.processarPagamento(valorTotal)) {
            return new ResultadoCompra(false, "Pagamento recusado: saldo insuficiente", null);
        }

        // 3. Reservar no estoque
        estoque.reservar(produto, quantidade);

        // 4. Agendar entrega
        entrega.agendarEntrega(produto, endereco, 5);

        // 5. Emitir nota fiscal
        String nota = notaFiscal.emitirNota(produto, quantidade, valorTotal);

        return new ResultadoCompra(true, "Compra realizada com sucesso!", nota);
    }
}