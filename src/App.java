import java.util.ArrayList;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        @SuppressWarnings("resource")
        Scanner reader = new Scanner(System.in);
        ArrayList<Pedido> listaPedidos = new ArrayList<>();
        int option = 0;
        int posicao = 0;

        do {
            System.out.println("=== SISTEMA DE PEDIDOS ===");
            System.out.println("1 - Cadastrar Pedido");
            System.out.println("2 - Inserir (mais) 1 item em 1 pedido específico");
            System.out.println("3 - Imprimir 1 pedido");
            System.out.println("4 - Imprimir todos os pedidos");
            System.out.println("0 - Sair");
            System.out.print("Digite uma opção: ");
            option = reader.nextInt();
            reader.nextLine(); // Limpar buffer

            switch (option) {
                case 1:
                    System.out.print("Digite a descrição do pedido: ");
                    String descricao = reader.nextLine();
                    System.out.print("Digite a data do pedido: ");
                    String data = reader.nextLine();

                    Pedido novoPedido = new Pedido(descricao, data);
                    listaPedidos.add(novoPedido);
                    System.out.println("Pedido cadastrado com sucesso!");
                    break;

                case 2:
                    if (listaPedidos.isEmpty()) {
                        System.out.println("Nenhum pedido cadastrado!");
                        break;
                    }

                    System.out.println("Pedidos disponíveis:");
                    for (int i = 0; i < listaPedidos.size(); i++) {
                        System.out.println(i + " - " + listaPedidos.get(i).getDescricao() +
                                " (" + listaPedidos.get(i).getData() + ")");
                    }

                    System.out.print("Digite a posição do pedido: ");
                    posicao = reader.nextInt();
                    reader.nextLine();

                    if (posicao >= 0 && posicao < listaPedidos.size()) {
                        System.out.print("Digite o nome do produto: ");
                        String produto = reader.nextLine();
                        System.out.print("Digite a quantidade: ");
                        int quantidade = reader.nextInt();
                        System.out.print("Digite o valor total: ");
                        float valorTotal = reader.nextFloat();
                        reader.nextLine();

                        ItemPedido novoItem = new ItemPedido(produto, quantidade, valorTotal);
                        listaPedidos.get(posicao).inserirItem(novoItem);
                    } else {
                        System.out.println("Posição inválida!");
                    }
                    break;

                case 3:
                    if (listaPedidos.isEmpty()) {
                        System.out.println("Nenhum pedido cadastrado!");
                        break;
                    }

                    System.out.println("Pedidos disponíveis:");
                    for (int i = 0; i < listaPedidos.size(); i++) {
                        System.out.println(i + " - " + listaPedidos.get(i).getDescricao() +
                                " (" + listaPedidos.get(i).getData() + ")");
                    }

                    System.out.print("Digite a posição do pedido a imprimir: ");
                    posicao = reader.nextInt();
                    reader.nextLine();

                    if (posicao >= 0 && posicao < listaPedidos.size()) {
                        listaPedidos.get(posicao).imprimirPedido();
                    } else {
                        System.out.println("Posição inválida!");
                    }
                    break;

                case 4:
                    if (listaPedidos.isEmpty()) {
                        System.out.println("Nenhum pedido cadastrado!");
                    } else {
                        System.out.println("=== TODOS OS PEDIDOS ===");
                        for (int i = 0; i < listaPedidos.size(); i++) {
                            System.out.println("Pedido " + i + ":");
                            listaPedidos.get(i).imprimirPedido();
                            System.out.println();
                        }
                    }
                    break;

                case 0:
                    System.out.println("Saindo do sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");
                    break;
            }
            System.out.println();
        } while (option != 0);
    }
}
