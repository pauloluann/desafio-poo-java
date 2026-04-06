public class Pedido {
    String descricao;
    double valorunitario;
    int quantidade;

    Pedido(String descriçao, double valorunitario, int quantidade) {
        this.descricao = descriçao;
        this.valorunitario = valorunitario;
        this.quantidade = quantidade;

    }

    double calcularTotal() {
        return valorunitario * quantidade;
    }

    String getDescricao() {
        return descricao;
    }

    int getQuantidade() {
        return quantidade;

    }
}
