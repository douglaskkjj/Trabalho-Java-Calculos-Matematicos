public class Increase {

    private double a;
    private double b;

    public Increase() {
    }

    public double incrementar(double a, double b){
        final double resultado1 = a + (a * (b / 100));
        return resultado1;
    }

}
