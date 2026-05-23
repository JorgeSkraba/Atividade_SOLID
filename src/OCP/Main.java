package OCP;

public class Main {
    static void main(String[] args) {
        EfetuarPagamento pagamentoCartao = new PagamentoCartao();
        EfetuarPagamento pagamentoDinheiro = new PagamentoDinheiro();
        EfetuarPagamento pagamentoPix = new PagamentoPix();

        pagamentoCartao.efetuarPagamento(1);
        pagamentoDinheiro.efetuarPagamento(12);
        pagamentoPix.efetuarPagamento(13);
    }
}
