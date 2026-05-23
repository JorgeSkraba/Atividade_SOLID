package ISP_e_DIP;

public class Pedido implements GerarRelatorio, GerenicarPedidos{
    @Override
    public void gerarRelatorio(){
        System.out.println("Relatório gerado!");
    }

    @Override
    public void gerarPedido(){
        System.out.println("Pedido feito!");
    }
}
