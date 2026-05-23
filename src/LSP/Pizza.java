package LSP;

public class Pizza extends Produto{
    private String nome;

    public void exibir_nome(){
        System.out.println("A pizza é: "+this.nome);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
