package org.example;

public class ServicoPagamento {

    private double saldoDisponivel;
    private boolean ultimoPagamentoAprovado = false;
    private double ultimoValorPago = 0;

    public ServicoPagamento(double saldoInicial) {
        this.saldoDisponivel = saldoInicial;
    }

    public boolean processarPagamento(double valor) {
        if (valor <= 0)
            throw new IllegalArgumentException("Valor de pagamento deve ser positivo");
        if (saldoDisponivel >= valor) {
            saldoDisponivel -= valor;
            ultimoPagamentoAprovado = true;
            ultimoValorPago = valor;
            return true;
        }
        ultimoPagamentoAprovado = false;
        return false;
    }

    public double getSaldoDisponivel()        { return saldoDisponivel; }
    public boolean isUltimoPagamentoAprovado(){ return ultimoPagamentoAprovado; }
    public double getUltimoValorPago()        { return ultimoValorPago; }
}