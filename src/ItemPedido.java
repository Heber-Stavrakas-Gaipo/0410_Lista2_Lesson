public class ItemPedido {
    private String produto;
    private int quant;
    private float valorTotal;

    public ItemPedido(String produto, int quant, float valorTotal) {
        this.produto = produto;
        this.quant = quant;
        this.valorTotal = valorTotal;
    }

    public String retornarItemPedido() {
        return "Produto: " + produto + " | Quantidade: " + quant + " | Valor Total: R$ " + valorTotal;
    }

    // Getters
    public String getProduto() {
        return produto;
    }

    public int getQuant() {
        return quant;
    }

    public float getValorTotal() {
        return valorTotal;
    }

    // Setters
    public void setProduto(String produto) {
        this.produto = produto;
    }

    public void setQuant(int quant) {
        if (quant > 0) {
            this.quant = quant;
        } else {
            System.out.println("Quantidade deve ser maior que zero!");
        }
    }

    public void setValorTotal(float valorTotal) {
        if (valorTotal >= 0) {
            this.valorTotal = valorTotal;
        } else {
            System.out.println("Valor total deve ser maior ou igual a zero!");
        }
    }
}