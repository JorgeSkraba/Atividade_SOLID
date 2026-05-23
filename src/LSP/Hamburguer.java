package LSP;

public class Hamburguer extends Produto{
    private String nome;

    public void exibir_nome(){
        System.out.println("O hamburguer é: "+this.nome);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
