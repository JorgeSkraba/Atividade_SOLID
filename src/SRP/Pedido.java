package SRP;

public class Pedido {

    private String pagamento;

    private String produto;

    private String cliente;

    public Pedido(String pagamento, String produto, String cliente) {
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

    public String getProduto() {
        return produto;
    }

    public void setProduto(String produto) {
        this.produto = produto;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }
}
