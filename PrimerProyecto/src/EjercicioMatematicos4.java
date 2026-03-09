import java.util.Random;

public class EjercicioMatematicos4 {
    static void main() {
        final var radio = 25;
        final var max = 100;
        final var min = 20;
        final var random = new Random();
        final var numeroAleatorio = random.nextInt(max - min + 1) + min;
        final var areaCirculo = Math.PI * Math.pow(numeroAleatorio, 2);
        final var perimetroCiruclo = 2 * Math.PI * numeroAleatorio;
        System.out.printf("Para un radio de %d se tiene un perimetro de %.3f y un área de %.3f."
                , numeroAleatorio, perimetroCiruclo, areaCirculo);


    }
}
