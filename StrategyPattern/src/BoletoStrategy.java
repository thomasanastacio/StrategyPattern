public class BoletoStrategy implements PagamentoStrategy {
    @Override
    public double calcularTotal(double valorOriginal) {
        double Desconto = valorOriginal * 0.95;
        return Desconto + 2.0;
    }
}