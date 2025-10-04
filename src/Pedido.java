public class Pedido {
    private String descricao;
    private String data;
    public ItemPedido[] itens;

    public Pedido(String descricao, String data) {
        this.descricao = descricao;
        this.data = data;
        this.itens = new ItemPedido[10];
    }

    public void inserirItem(ItemPedido item) {
        // Encontrar primeira posição vazia
        for (int i = 0; i < itens.length; i++) {
            if (itens[i] == null) {
                itens[i] = item;
                System.out.println("Item inserido com sucesso!");
                return;
            }
        }
        System.out.println("Erro: Pedido já possui o máximo de 10 itens!");
    }

    public void imprimirPedido() {
        System.out.println("=== DADOS DO PEDIDO ===");
        System.out.println("Descrição: " + descricao);
        System.out.println("Data: " + data);
        System.out.println("Itens do pedido:");
        
        boolean temItens = false;
        for (int i = 0; i < itens.length; i++) {
            if (itens[i] != null) {
                System.out.println((i + 1) + " - " + itens[i].retornarItemPedido());
                temItens = true;
            }
        }
        
        if (!temItens) {
            System.out.println("Nenhum item cadastrado neste pedido.");
        }
        System.out.println("========================");
    }

    // Getters
    public String getDescricao() {
        return descricao;
    }

    public String getData() {
        return data;
    }

    public ItemPedido[] getItens() {
        return itens;
    }

    // Setters
    public void setDescricao(String descricao) {
        if (descricao != null && !descricao.trim().isEmpty()) {
            this.descricao = descricao;
        } else {
            System.out.println("Descrição não pode ser vazia ou nula!");
        }
    }

    public void setData(String data) {
        if (data != null && !data.trim().isEmpty()) {
            this.data = data;
        } else {
            System.out.println("Data não pode ser vazia ou nula!");
        }
    }

    public void setItens(ItemPedido[] itens) {
        if (itens != null && itens.length == 10) {
            this.itens = itens;
        } else {
            System.out.println("Array de itens deve ter exatamente 10 posições!");
        }
    }

    // Método auxiliar para contar itens (não está no diagrama, mas é necessário para o App)
    public int contarItens() {
        int contador = 0;
        for (int i = 0; i < itens.length; i++) {
            if (itens[i] != null) {
                contador++;
            }
        }
        return contador;
    }
}