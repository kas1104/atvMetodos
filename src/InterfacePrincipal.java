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
        //Métodos das classes instanciados
        Scanner sc = new Scanner(System.in);
        ListaProdutos produto = new ListaProdutos();
        Produtos[] listaCarrinho = new Produtos[5];

        //Titulo do sistema
        System.out.println("##############Bem vindo á Loja!!!##############");
        //Variável usada para impedir com que haja erros ao guarda os valores dentro do vetor lista
        int decidir = 0;

        //Estrutura de repetição while que usada para impedir quaisquer erros ao guarda os valores dentro do vetor lista
        while(decidir != 4) {

            //Mensagens perguntando ao usuário quais operações ele deseja realizar dentro do sistema
            System.out.println("1- Ver os produtos\n2- Adicionar Produto ao carrinho\n3- Mostrar Carrinho");
            decidir = sc.nextInt();

            //Estrutura condicional if que retorna ao menu principal caso ele digite um valor que não está na lista acima
            if(decidir >= 4){
                break;
            }

            //Método que puxa a função exibirProdutos
            exibirProdutos(decidir, produto, sc, listaCarrinho);
        }
    }

    //Função que redireciona para a opção que o usuário escolheu
    //Ele recebe as variáveis instanciadas da classe principal, para evitar o reset dentro da memória
    public static void exibirProdutos(int decidir, ListaProdutos exibir, Scanner sc, Produtos[] listaCarrinho){

        //Estrutura condicional que redireciona para a função dependendo do número selecionado
        switch (decidir){
            case 1:
                //Método instanciado da classe entidade filha, que exibe todos os produtos cadastrados
                exibir.exibirListaProdutos();

                //Parâmetro break utilizado para retornar a função principal sem necessidade de chamá-la por método, assim evitando o reset na memória
                break;
            case 2:
                //Método que puxa a função de adicionar um produto ao carrinho
                listaDeCompras(exibir, sc, listaCarrinho);

                //Parâmetro break utilizado para retornar a função principal sem necessidade de chamá-la por método, assim evitando o reset na memoria
                break;
            case 3:
                //Método que exibe os valores dentro do carrinho
                mostrarCarrinho(listaCarrinho);

                //Parâmetro break utilizado para retornar a função principal sem necessidade de chama-la por método, assim evitando o reset na memoria
                break;
        }
    }

    //Função que adiciona os valores a lista
    //Os parametros que ele recebe são referentes as variaveis da classe Filha, do sccanner e do vetor
    public static void listaDeCompras(ListaProdutos exibir, Scanner sc, Produtos[] listaCarrinho){

        //Estrutura de repetição  utilizada para perguntar se o usuario quer adicionar um item ao carrinho
        for(int i = 0; i < listaCarrinho.length; i++) {

            //Mensagem que pergunta ao usuario se ele quer adicionar um item ao carrinho
            System.out.println("Deseja adicionar um item ao carrinho? 1-- sim ou 2-- não");

            //Varivel que recebe a resposta do usuario
            int decidir = sc.nextInt();

            //Estrutura de condição que verifica se o usuario quer ou não adicionar um item ao carrinho
            //Caso o usuario queira adicionar o item ao carrinho é realizado todo este parametro
            if(decidir == 1) {

                //Mensagem que pergunta ao usuario qual produto que ele quer buscar
                //Parametro que limpa o buffer da memoria
                sc.nextLine();
                System.out.println("Qual produto você quer buscar: 'Digite marca ou tipo do produto'");
                String nomeFiltro = sc.nextLine();

                //Exibir lista com nome Filtrado
                //Estrutura de repetição que recebe todas as chaves e os valores dentro da collection da classe filha
                for (Map.Entry<String, Double> exibirProdutos : exibir.ListaProdutos().entrySet()) {

                    //Estrutura de condição que retorna apenas os valores dentro da collection referente ao que o usuario está procurando
                    if (exibirProdutos.getKey().toLowerCase().contains(nomeFiltro.toLowerCase())) {
                        System.out.println(exibirProdutos.getKey() + " " + exibirProdutos.getValue());
                    }
                }

                //Caixa que pergunta qual dos itens exibidos ele quer adicionar ao carrinho
                System.out.println("\nQual deste itens quer adicionar ao carrinho? escreva o produto e a marca");
                String nomeAdicionar = sc.nextLine();

                //Estrutura de repetição que recebe todas as chaves os valores dentro da collection da classe filha
                for (Map.Entry<String, Double> adicionarAoCarrinho : exibir.ListaProdutos().entrySet()) {

                    //Estrutura condicional que verifica se o carrinho está cheio, impedindo o usuario de adicionar outro elemento na lista
                    if (listaCarrinho[listaCarrinho.length - 1] != null) {
                        System.out.println("O carrinho está cheio");

                        //Parametro return que retorna para a função principal sem haver reset na memoria
                        return;
                    }
                    //Estrutura de condição que verifica o item digitado pelo usuario
                    else if (adicionarAoCarrinho.getKey().toLowerCase().contains(nomeAdicionar.toLowerCase())) {

                        //Estrutura de repetição que irá percorrer todas as posições dentro da lista do carrinho
                        for(int j = 0; j < listaCarrinho.length;j++) {

                            //Estrutura Condicional que irá adicionar o item a uma posição que estiver vazia
                            if(listaCarrinho[j] == null){

                            //Objeto itemProduto que instancia a classe filha para receber a chave e o valor do item que o usuario deseja
                            ListaProdutos itemProduto = new ListaProdutos(adicionarAoCarrinho.getKey(), adicionarAoCarrinho.getValue());
                            listaCarrinho[j] = itemProduto;
                            System.out.println("O produto adicionado foi: " + itemProduto);

                            //Parametro return que retorna para a função principal sem haver reset na memoria
                            return;

                            }
                        }
                    }
                }
            }
            //Caso o usuario não queira adicionar um valor ao carrinho, ele irá retorna ao menu principal
            else{
                break;
            }
            //Fim do for
        }
        }

        //Função que exibe todos itens dentro da lista Carrinho
        public static void mostrarCarrinho(Produtos[] listaProdutos){

        //Variaveis utilizadas para verificar se ocarrinho está vazio e exibir o total dos valores
        boolean carrinhoItens = false;
        Double total = 0.0;

        //Estrutura de repetição que ira percorrer todas as posições dentro da lista
            for(int x = 0; x < listaProdutos.length; x++){

                //Estrutura Condicional que irá retornar apenas as posições preenchidas dentro da lista
                if(listaProdutos[x] != null) {
                    System.out.println(listaProdutos[x]);

                //Variavel que recebe apenas os preços dentro da lista e calcula a cada posição percorrida
                total += listaProdutos[x].getPreco();

                //Variavel carrinho itens que altera o valor booleano para true caso exista valores dentro da lista
                carrinhoItens = true;
                }

                //Caso o valore boolean seja verdadeiro ele mostrara que o carrinho está vazio
                if(!carrinhoItens){
                    System.out.println("Carrinho vazio");
                }
            }

            //Mensagem que exibe o total das compras
            System.out.println("O valor total do carrinho é: " + total);
        }
    }

