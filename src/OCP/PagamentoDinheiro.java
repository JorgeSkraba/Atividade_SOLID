package OCP;

public class PagamentoDinheiro implements EfetuarPagamento{
    @Override
    public void efetuarPagamento(float valor){
        System.out.println("Foi realizado um pagamento no valor de: R$"+valor +" reais utilizando dinheiro" );
    }
}
