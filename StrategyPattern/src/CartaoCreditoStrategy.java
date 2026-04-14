public class CartaoCreditoStrategy implements PagamentoStrategy {
    @Override
    public double calcularTotal(double valorOriginal) {
        return valorOriginal * 1.05;
    }
}