public class Sampling {

    private double a;
    private double b;

    public Sampling() {
    }

    public double CalcularPercent(double a, double b){
        final double resultado = (a * b) / 100;
        return resultado;
    }
}
