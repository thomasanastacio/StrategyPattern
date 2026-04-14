public class Main {
    public static void main(String[] args) {
        double valorPedido = 200.0;

        Pedido pedido1 = new Pedido(valorPedido, new CartaoCreditoStrategy());
        System.out.printf("Pagamento com Cartão: R$ %.1f\n", pedido1.calcularTotal());

        Pedido pedido2 = new Pedido(valorPedido, new PixStrategy());
        System.out.printf("Pagamento com Pix: R$ %.1f\n", pedido2.calcularTotal());

        Pedido pedido3 = new Pedido(valorPedido, new BoletoStrategy());
        System.out.printf("Pagamento com Boleto: R$ %.1f\n", pedido3.calcularTotal());

        System.out.println("\nAlterando forma de pagamento...");
        Pedido pedidoDinamico = new Pedido(valorPedido, new CartaoCreditoStrategy());
        pedidoDinamico.alterarEstrategia(new PixStrategy());
        System.out.printf("Novo total com Pix: R$ %.1f\n", pedidoDinamico.calcularTotal());
    }
}