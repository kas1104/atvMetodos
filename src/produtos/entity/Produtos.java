package produtos.entity;

public class Produtos {
    private String nome;
    private Double preco;

    public Produtos(String nome, Double preco){
        this.nome = nome;
        this.preco = preco;

    }

    public Produtos() {
        
    }

    public String getNome() {
        return nome;
    }

    public Double getPreco() {
        return preco;
    }


    public void exibirListaProdutos() {
    }

    @Override
    public String toString() {
        return "Produtos " +
                "nome: " + nome + '\'' +
                ", preco: " + preco;
    }
}
