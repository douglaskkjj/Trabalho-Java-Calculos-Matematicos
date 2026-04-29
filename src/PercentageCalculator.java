public class PercentageCalculator {
    private double a;
    private double b;

    public PercentageCalculator() {
    }

    public double Calcular(double a, double b){
        final double resultado = (b / a) * 100;
        return resultado;
    }
}
