public class TestMathUtils {
    public static void main(String[] args) {

        System.out.println("Teste desconto:");
        System.out.println(MathUtils.aplicarDesconto(100, 10)); // 90

        System.out.println("Teste acréscimo:");
        System.out.println(MathUtils.aplicarAcrescimo(100, 10)); // 110

        System.out.println("Teste porcentagem:");
        System.out.println(MathUtils.calcularPorcentagem(200, 50)); // 25

        System.out.println("Teste regra de três:");
        System.out.println(MathUtils.regraTres(2, 10, 5)); // 25
    }
}