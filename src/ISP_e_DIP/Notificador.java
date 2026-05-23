package ISP_e_DIP;

public class Notificador {
    private EnviarNotificacao notificacao;

    public Notificador(EnviarNotificacao notificacao){
        this.notificacao = notificacao;
    }

    public void alertarMulta(){
        notificacao.enviar("mensagem enviada!");
    }
}
