public class EjercicioPrintf {
    static void main() {
        final var numeroGatos = 5;
        final var peso = 13.2;
        final var libroFavorito = "Hola mundo 123";
        final var esBajo = false;
        final var inicial = 'R';
        /*
        Datos con printf, la abreviación es con souf
        int                 %d
        String              %s
        char                %c
        double              %f  si se usa %.Xf donde .X son los decimales que va a tomar
        boolean             %b
        salto de linea      %n
         */
        System.out.printf("Hola tengo %d gatos%n", numeroGatos);
        System.out.printf("%.2f es mi peso%n", peso);
        System.out.printf("Mi libro favorito es %s y lo leo todas las noches%n", libroFavorito);
        System.out.printf("Mi inicial es %c%n", inicial);
        System.out.printf("Si me preguntan si soy bajo la respuesta es %b", esBajo);
    }
}
