package ISP_e_DIP;

public class Main {
    static void main(String[] args) {
        //ISP
        Entrega entrega = new Entrega();
        entrega.gerarEntrega();
        entrega.gerarRelatorio();

        Pedido pedido = new Pedido();
        pedido.gerarPedido();
        pedido.gerarRelatorio();


        //DIP
        EnviarNotificacao envioEmail = new EnvioEmail();
        EnviarNotificacao envioSMS = new EnvioSMS();
        EnviarNotificacao envioWhatApp = new EnvioWhatsApp();

        Notificador notificador = new Notificador(envioEmail);
        Notificador notificador2 = new Notificador(envioWhatApp);
        Notificador notificador3 = new Notificador(envioSMS);

        notificador.alertarMulta();
        notificador2.alertarMulta();
        notificador3.alertarMulta();
    }
}
