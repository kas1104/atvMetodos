package produtos.entity;

import java.util.HashMap;
import java.util.Map;

public class ListaProdutos extends Produtos {


    public ListaProdutos(String nome, Double preco) {
        super(nome, preco);
    }

    public ListaProdutos(){
        super();

    }

    public Map<String, Double> ListaProdutos() {
        Map<String, Double> Produtos = new HashMap();

        Produtos.put("TV Samsung 50 Polegadas", 3400.00);
        Produtos.put("TV AOC 35 POLEGADAS", 1200.00);
        Produtos.put("TV ROKU 30 POLEGADAS", 1000.00);
        Produtos.put("TV PHILIPS 48 POLEGADAS", 2300.00);
        Produtos.put("TV LG 65 POLEGADAS", 4000.00);


        Produtos.put("Radio com antena", 60.00);
        Produtos.put("Radio digital", 100.00);
        Produtos.put("Radio com toca CD", 130.00);

        Produtos.put("Playstation 5", 3820.00);
        Produtos.put("Xbox Series X", 4000.00);
        Produtos.put("Nintendo Switch 2", 3620.00);

        Produtos.put("Samsung A12", 2020.00);
        Produtos.put("Ipad", 4000.00);
        Produtos.put("Xiomi mi Pad 4", 3620.00);

        Produtos.put("Samsung S27", 4820.00);
        Produtos.put("Iphone 20", 18000.00);
        Produtos.put("Xiaomi mi 15", 6620.00);

        return Produtos;
    }

    @Override
    public void exibirListaProdutos() {

        System.out.println("!!Televisões!!");
        for (Map.Entry<String, Double> listaTelevisoes : ListaProdutos().entrySet()) {
            System.out.println("Nome: " + listaTelevisoes.getKey() + ", Preço: " + listaTelevisoes.getValue());
        }

    }

}
