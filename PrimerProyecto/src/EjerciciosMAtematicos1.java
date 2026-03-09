public class EjerciciosMAtematicos1 {
    static void main() {
        final var velocidadInicial = 15.24; //velocidad inicial
        final var aceleracion = 3.75; //aceleración
        final var tiempo = 5; //tiempo
        final var velocidadFinal = velocidadInicial + aceleracion * tiempo; //velocidad final
        System.out.printf("Para una velocidad inicial %.3f, una aceleración %.3f y un tiempo %d." +
                        "Se tiene una velocidad final %.3f usando MRUV.", velocidadInicial
                , aceleracion, tiempo, velocidadFinal);
    }
}
