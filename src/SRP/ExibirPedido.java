package SRP;

public class ExibirPedido {
    public void exibir (Pedido pedido){
        System.out.println("O produto do pedido é: " + pedido.getProduto());
        System.out.println("O cliente do pedido é: " + pedido.getCliente());
        System.out.println("O método de pagamento do pedido é: " + pedido.getPagamento());
    }
}
