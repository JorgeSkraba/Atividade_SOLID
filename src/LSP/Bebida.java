package LSP;

public class Bebida extends Produto{
    private String nome;

    @Override
    public void exibir_nome(){
        System.out.println("A bebida é: "+this.nome);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
