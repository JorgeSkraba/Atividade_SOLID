package ISP_e_DIP;

public class EnvioEmail implements EnviarNotificacao {
    @Override
    public void enviar(String mensagem){
        System.out.println(mensagem);
    }
}
