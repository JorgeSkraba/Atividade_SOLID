package ISP_e_DIP;

public class EnvioSMS implements EnviarNotificacao{
    @Override
    public void enviar(String mensagem){
        System.out.println(mensagem);
    }
}
