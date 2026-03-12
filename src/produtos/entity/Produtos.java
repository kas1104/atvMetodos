package produtos.entity;


//Classe Mãe que possui todos os atributos que serão reutilizados nas classes filhas
public class Produtos {
    //Atributos nome e preço
    private String nome;
    private Double preco;

    //Construtor que instancia as variaveis nome e preço que o usuario ira adicionar a lista
    public Produtos(String nome, Double preco){
        this.nome = nome;
        this.preco = preco;

    }

    //Construtor sem nenhum parametro que irá ser utiliado apenas para instanciar outros objetos
    public Produtos() {
        
    }

    //Função que retorna apenas os valores do atributo Nome
    public String getNome() {
        return nome;
    }

    //Função que retorna apenas os valores do atributo Preco
    public Double getPreco() {
        return preco;
    }

    //Função que exibe os produtos dentro da classe filha
    public void exibirListaProdutos() {
    }

    //Sobreescrita toString para exibir os atributos nome e preco
    @Override
    public String toString() {
        return "Produtos " +
                "nome: " + nome + '\'' +
                ", preco: " + preco;
    }
}
