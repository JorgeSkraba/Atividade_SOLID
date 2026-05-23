package ISP_e_DIP;

public class EnvioWhatsApp implements EnviarNotificacao{
    @Override
    public void enviar(String mensagem){
        System.out.println(mensagem);
    }
}
