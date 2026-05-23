package SRP;

import java.util.List;

public class PedidosSalvos {

    private List<Pedido> pedidos;

    public PedidosSalvos(List<Pedido> pedidos) {
        this.pedidos = pedidos;
    }

    public void salvar (Pedido pedido){
        this.pedidos.add(pedido);
    }

    public void exibir (){
        for (Pedido pedido : pedidos){
            System.out.println("cliente: "+pedido.getCliente()+"    produto: "+pedido.getProduto().getNome()+"    pagamento: "+pedido.getPagamento());
        }
    }

    public List<Pedido> getPedidos() {
        return pedidos;
    }

    public void setPedidos(List<Pedido> pedidos) {
        this.pedidos = pedidos;
    }
}
