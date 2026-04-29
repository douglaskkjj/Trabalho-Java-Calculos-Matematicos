public class ApplyDiscount {

    private double a;
    private double b;

    public ApplyDiscount() {
    }

    public double Resultado (double a, double b){
        final double resultado1 = a - (a * (b / 100));
        return resultado1;
    }


}
