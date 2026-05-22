package OCP;

public class PagamentoPix implements EfetuarPagamento{
    @Override
    public void efetuarPagamento(float valor){
        System.out.println("Foi realizado um pix no valor de: R$"+valor +" reais" );
    }
}
