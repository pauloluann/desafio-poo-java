public class Main {
    public static void main(String[] args) {

        Cliente cliente = new Cliente("Paulo Luan", 5);
        System.out.println("========== CONTA DO RESTAURANTE ==========");
        System.out.println("Cliente: " + cliente.nomeMaiusculo());
        System.out.println("Primeiro nome: " + cliente.getPrimeiroNome());
        System.out.println("Mesa: " + cliente.mesa);


        Pedido p1 = new Pedido("Pizza", 45.0, 1);
        Pedido p2 = new Pedido("Lasanha", 25.0, 2);
        Pedido p3 = new Pedido("Torta", 30.0, 3);

        ContaRestaurante conta = new ContaRestaurante(cliente, p1, p2, p3);
        System.out.println("--------------------------------------------");

        Pedido[] pedidos = conta.getPedidos();
        for (int i = 0; i < 3; i++) {
            System.out.println((i + 1) + " - " + pedidos[i].getDescricao() + " | " + "Quantidade: " + pedidos[i].getQuantidade() + " | " + "Total: R$ " + pedidos[i].calcularTotal());

        }
        System.out.println("--------------------------------------------");
        System.out.println("Subtotal: R$ " + conta.calcularSubtotal());
        System.out.println("Taxa de Serviço: R$ " + conta.calcularTaxaServico());
        System.out.println("Desconto: R$ " + conta.calcularDesconto());
        System.out.println("Valor final: R$ " + conta.calcularValorFinal());
        System.out.println("--------------------------------------------");

    }
}