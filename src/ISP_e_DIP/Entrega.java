package ISP_e_DIP;

public class Entrega implements GerenciarEntregas, GerarRelatorio{

    @Override
    public void gerarEntrega(){
        System.out.println(("Entrega feita!"));
    }

    @Override
    public void gerarRelatorio(){
        System.out.println("Relatório da entrega Gerado!");
    }
}
