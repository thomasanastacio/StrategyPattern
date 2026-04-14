public class PixStrategy implements PagamentoStrategy {
    @Override
    public double calcularTotal(double valorOriginal) {
        return valorOriginal * 0.90;
    }
}