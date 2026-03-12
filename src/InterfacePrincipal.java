//Conexões com as classes entidade pai e filho
import produtos.entity.Produtos;
import produtos.entity.ListaProdutos;

//Bibliotecas
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class InterfacePrincipal {

    //Função principal
    public static void main(String[] args){
        //Metodos das classes instanciados
        Scanner sc = new Scanner(System.in);
        ListaProdutos produto = new ListaProdutos();
        Produtos[] listaCarrinho = new Produtos[5];

        //Titulo do sistema
        System.out.println("##############Bem vindo á Loja!!!##############");
        //Variavel usada para impedir com que haja erros ao guarda os valores dentro do vetor lista
        int decidir = 0;

        //Estrutura de repetição while que usada para impedir quaisquer erros ao guardas os valores dentro do vetor lista
        while(decidir != 4) {
            //Mensagens perguntando ao usuario quais operações ele deseja realizar dentro do sistema
            System.out.println("1- Ver os produtos\n2- Adicionar Produto ao carrinho\n3- Mostrar Carrinho");
            decidir = sc.nextInt();

            if(decidir == 4){
                break;
            }

            //Metodo que puxa a função exibirProdutos para
            exibirProdutos(decidir, produto, sc, listaCarrinho);
        }
    }

    public static void exibirProdutos(int decidir, ListaProdutos exibir, Scanner sc, Produtos[] listaCarrinho){
        switch (decidir){
            case 1:
                exibir.exibirListaProdutos();
                break;
            case 2:
                listaDeCompras(exibir, sc, listaCarrinho);
                break;
            case 3:
                mostrarCarrinho(listaCarrinho);
                //Parametro Break é utilizado para sair de um metodo e voltar para a função principal, evitando o reset da memoria
                break;
            default:
                System.out.println("Digite um valor valido");
                break;
        }
    }

    public static void listaDeCompras(ListaProdutos exibir, Scanner sc, Produtos[] listaCarrinho){
        Double Total = 0.0;

        for(int i = 0; i < listaCarrinho.length; i++) {

            sc.nextLine();
            System.out.println("Deseja realizar uma busca? 1-- sim ou 2-- não");
            int decidir = sc.nextInt();

            if(decidir == 1) {

                sc.nextLine();
                System.out.println("Qual produto você quer buscar: ");
                String nomeFiltro = sc.nextLine();

                //Exibir lista com nome Filtrado
                for (Map.Entry<String, Double> exibirProdutos : exibir.ListaProdutos().entrySet()) {

                    if (exibirProdutos.getKey().toLowerCase().contains(nomeFiltro.toLowerCase())) {
                        System.out.println(exibirProdutos.getKey() + " " + exibirProdutos.getValue());
                    }
                }

                System.out.println("\nQual deste itens quer adicionar ao carrinho? escreva o produto e a marca");
                String nomeAdicionar = sc.nextLine();


                for (Map.Entry<String, Double> adicionarAoCarrinho : exibir.ListaProdutos().entrySet()) {

                    if (listaCarrinho[listaCarrinho.length - 1] != null) {
                        System.out.println("O carrinho está cheio");
                        return;
                    }
                    else if (adicionarAoCarrinho.getKey().toLowerCase().contains(nomeAdicionar.toLowerCase())) {
                        for(int j = 0; j < listaCarrinho.length;j++) {
                            if(listaCarrinho[j] == null){
                            ListaProdutos itemProduto = new ListaProdutos(adicionarAoCarrinho.getKey(), adicionarAoCarrinho.getValue());
                            listaCarrinho[j] = itemProduto;
                            System.out.println("O produto adicionado foi: " + itemProduto);
                            return;

                            }
                        }
                    }
                }
            }
            else{
                break;
            }
            //Fim do for
        }
        }

        public static void mostrarCarrinho(Produtos[] listaProdutos){
        boolean carrinhoItens = false;
        Double total = 0.0;

            for(int x = 0; x < listaProdutos.length; x++){
                if(listaProdutos[x] != null) {
                    System.out.println(listaProdutos[x]);

                total += listaProdutos[x].getPreco();
                carrinhoItens = true;
                }

                if(!carrinhoItens){
                    System.out.println("Carrinho vazio");
                }
                else{


                }
            }

            System.out.println("O valor total do carrinho é: " + total);
        }
    }

