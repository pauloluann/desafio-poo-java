public class ContaRestaurante {
    Cliente cliente;
    Pedido pedido1;
    Pedido pedido2;
    Pedido pedido3;
    double subtotal;


    ContaRestaurante(Cliente cliente, Pedido pedido1, Pedido pedido2, Pedido pedido3) {

        this.cliente = cliente;
        this.pedido1 = pedido1;
        this.pedido2 = pedido2;
        this.pedido3 = pedido3;

    }
    double calcularSubtotal() {
        return pedido1.calcularTotal() + pedido2.calcularTotal() + pedido3.calcularTotal();

    }
    Pedido[] getPedidos() {
        return new Pedido[]{pedido1, pedido2, pedido3};

    }
    double calcularTaxaServico() {
        if (calcularSubtotal() > 100) {
            return calcularSubtotal() * 0.10;
        } else {
            return calcularSubtotal() * 0.05;
        }
    }
    double calcularDesconto() {

        String nome = cliente.getPrimeiroNome();
        String letra = nome.substring(0, 1);

        if (letra.toUpperCase(). equals("A")) {
            return 15;
        } else {
            return 0;

        }
    }
    double calcularValorFinal() {
        return calcularSubtotal() + calcularTaxaServico() - calcularDesconto();

    }

}
