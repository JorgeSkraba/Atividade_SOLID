package SRP;

import LSP.Produto;

public class Pedido {

    private String pagamento;

    private Produto produto;

    private String cliente;

    public Pedido(String pagamento, Produto produto, String cliente) {
        this.pagamento = pagamento;
        this.produto = produto;
        this.cliente = cliente;
    }

    public String getPagamento() {
        return pagamento;
    }

    public void setPagamento(String pagamento) {
        this.pagamento = pagamento;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }
}
