package LSP;

public class Main {
    static void main(String[] args) {
        Produto bebida = new Bebida();
        bebida.setNome("coca_cola");
        bebida.exibir_nome();

        Produto hamburguer = new Hamburguer();
        hamburguer.setNome("x-tudo");
        hamburguer.exibir_nome();

        Produto pizza = new Pizza();
        pizza.setNome("Marguerita");
        pizza.exibir_nome();

        Produto produto = new Produto();
        produto.setNome("Produto");
        produto.exibir_nome();
    }
}
