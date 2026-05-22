package OCP;

public class PagamentoCartao implements EfetuarPagamento{
    @Override
    public void efetuarPagamento(float valor){
        System.out.println("Foi realizado um pagamento no valor de: R$"+valor +" reais no cartão");
    }
}
