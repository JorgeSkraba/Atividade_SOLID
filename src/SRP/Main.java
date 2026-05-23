package SRP;

import LSP.Produto;

import java.util.ArrayList;
import java.util.List;

public class Main {
    static void main(String[] args) {
        Produto produto = new Produto();
        ExibirPedido exibirPedido = new ExibirPedido();
        Pedido pedido = new Pedido("pix", produto, "joao");

        exibirPedido.exibir(pedido);

        List<Pedido> pedidos = new ArrayList<>();

        PedidosSalvos pedidosSalvos = new PedidosSalvos(pedidos);

        pedidosSalvos.salvar(pedido);

        pedidosSalvos.exibir();
    }
}
