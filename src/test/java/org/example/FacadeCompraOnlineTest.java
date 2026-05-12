package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FacadeCompraOnlineTest {

    private ServicoEstoque    estoque;
    private ServicoPagamento  pagamento;
    private ServicoEntrega    entrega;
    private ServicoNotaFiscal notaFiscal;
    private FacadeCompraOnline facade;

    @BeforeEach
    void configurar() {
        estoque    = new ServicoEstoque();
        pagamento  = new ServicoPagamento(1000.0);
        entrega    = new ServicoEntrega();
        notaFiscal = new ServicoNotaFiscal();
        facade     = new FacadeCompraOnline(estoque, pagamento, entrega, notaFiscal);

        estoque.adicionarProduto("Notebook", 5);
        estoque.adicionarProduto("Mouse", 10);
    }

    // -- Compra bem-sucedida ----------------------------------------------

    @Test
    void compraBemSucedidaRetornaSucesso() {
        ResultadoCompra resultado = facade.realizarCompra("Notebook", 1, 800.0, "Rua A, 123");
        assertTrue(resultado.isSucesso());
    }

    @Test
    void compraBemSucedidaRetornaMensagemCorreta() {
        ResultadoCompra resultado = facade.realizarCompra("Mouse", 1, 50.0, "Rua B, 456");
        assertEquals("Compra realizada com sucesso!", resultado.getMensagem());
    }

    @Test
    void compraBemSucedidaEmiteNotaFiscal() {
        ResultadoCompra resultado = facade.realizarCompra("Mouse", 2, 100.0, "Rua C, 789");
        assertNotNull(resultado.getNotaFiscal());
        assertTrue(resultado.getNotaFiscal().contains("Mouse"));
    }

    @Test
    void compraBemSucedidaDebitaSaldo() {
        facade.realizarCompra("Mouse", 1, 50.0, "Rua A, 1");
        assertEquals(950.0, pagamento.getSaldoDisponivel(), 0.001);
    }

    @Test
    void compraBemSucedidaReduzEstoque() {
        facade.realizarCompra("Notebook", 2, 400.0, "Rua A, 1");
        assertEquals(3, estoque.getQuantidade("Notebook"));
    }

    @Test
    void compraBemSucedidaAgendaEntrega() {
        facade.realizarCompra("Mouse", 1, 50.0, "Rua Z, 99");
        assertTrue(entrega.isEntregaAgendada());
        assertEquals("Rua Z, 99", entrega.getEnderecoEntrega());
    }

    // -- Estoque insuficiente ---------------------------------------------

    @Test
    void estoqueInsuficienteRetornaFalha() {
        ResultadoCompra resultado = facade.realizarCompra("Notebook", 10, 8000.0, "Rua A, 1");
        assertFalse(resultado.isSucesso());
    }

    @Test
    void estoqueInsuficienteMensagemCorreta() {
        ResultadoCompra resultado = facade.realizarCompra("Notebook", 10, 8000.0, "Rua A, 1");
        assertEquals("Produto indisponivel em estoque", resultado.getMensagem());
    }

    @Test
    void estoqueInsuficienteNaoDebitaSaldo() {
        facade.realizarCompra("Notebook", 10, 8000.0, "Rua A, 1");
        assertEquals(1000.0, pagamento.getSaldoDisponivel(), 0.001);
    }

    @Test
    void estoqueInsuficienteNaoEmiteNota() {
        facade.realizarCompra("Notebook", 10, 8000.0, "Rua A, 1");
        assertFalse(notaFiscal.notaEmitida());
    }

    // -- Pagamento recusado -----------------------------------------------

    @Test
    void pagamentoRecusadoRetornaFalha() {
        ResultadoCompra resultado = facade.realizarCompra("Notebook", 1, 9999.0, "Rua A, 1");
        assertFalse(resultado.isSucesso());
    }

    @Test
    void pagamentoRecusadoMensagemCorreta() {
        ResultadoCompra resultado = facade.realizarCompra("Notebook", 1, 9999.0, "Rua A, 1");
        assertEquals("Pagamento recusado: saldo insuficiente", resultado.getMensagem());
    }

    @Test
    void pagamentoRecusadoNaoAgendaEntrega() {
        facade.realizarCompra("Notebook", 1, 9999.0, "Rua A, 1");
        assertFalse(entrega.isEntregaAgendada());
    }

    @Test
    void pagamentoRecusadoNaoAlteraEstoque() {
        facade.realizarCompra("Notebook", 1, 9999.0, "Rua A, 1");
        assertEquals(5, estoque.getQuantidade("Notebook"));
    }
}