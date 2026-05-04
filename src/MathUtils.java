public class MathUtils {

    // desconto
    public static double aplicarDesconto(double valor, double porcentagem) {
        return valor - (valor * porcentagem / 100);
    }

    // acrescimo
    public static double aplicarAcrescimo(double valor, double porcentagem) {
        return valor + (valor * porcentagem / 100);
    }

    // amostragem 1
    public static double amostragem(double total, double porcentagem){
        return (total * porcentagem) / 100;
    }

    // porcentagem
    public static double calcularPorcentagem(double total, double parte) {
        return (parte / total) * 100;
    }

    // regra de três
    public static double regraTres(double a, double b, double r1) {
        return (b * r1) / a;
    }
}