package LSP;

public class Produto{
    private String nome;

    public void exibir_nome(){
        System.out.println("O produto é: "+this.nome);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
