import java.util.Scanner;

/**
 * Clase con métodos de utilidad para la entrada de datos por teclado y el manejo de días de la semana.
 */
public class Utilidades {
    public static String leerCadena(Scanner teclado, String s) {
        System.out.print(s);
        String linea= teclado.nextLine();
        // Muestra un mensaje y lee una cadena (línea completa) por teclado
        return linea; // @todo MODIFICAR PARA DEVOLVER LA CADENA LEÍDA
    }
    public static int leerNumero(Scanner teclado, String mensaje, int minimo, int maximo) {
        int numero = 0;
        boolean valido = false;
        while (!valido) {
            System.out.print(mensaje);
            String cadena = teclado.nextLine();
            try{
                numero = Integer.parseInt(cadena);
                valido = numero >= minimo && numero <= maximo;
            }catch(NumberFormatException e){
                valido = false;
            }
        }
        // Muestra un mensaje y lee un número por teclado (si no es un número o está fuera de rango, vuelve a
        // solicitarlo)
        return numero; // @todo MODIFICAR PARA DEVOLVER EL NÚMERO LEÍDO
    }
    /**
     * 1-Inicializar la variable int i = -1( un valor que representa "día no válido") para forzar a que el bucle se ejecute al menos una vez.
     * 2-Bucle while(i == -1) repite todo lo que hay dentro de sus llaves mientras el usuario no escriba un día correcto.
     * 3-System.out.print(mensaje) muestra el mensaje y String dia = teclado.nextLine(); guarda el texto que el usuario escribe.
     * 4-i = diaSemanaAPosicion(dia); llama a otro método auxiliar que convierte la letra (L, M, X, J, V, S, D) en un número del 0 al 6. Si el usuario escribió algo incorrecto, ese método devuelve -1 y el bucle vuelve a empezar.
     * 5-return i se ejecuta cuando el usuario por fin introduce un día válido (haciendo que i deje de valer -1 y se rompa el bucle), devolviendo el número correspondiente a ese día.
     */
    public static int leerDiaDeLaSemana(Scanner teclado, String mensaje) {
        int i=-1;
        while(i==-1){
           System.out.print(mensaje);
           String dia = teclado.nextLine();
           i= diaSemanaAPosicion(dia);
       }
        return i;

        // Muestra un mensaje, lee un día de la semana por teclado (L, M, X, J, V, S, D) y devuelve su posición
        // dentro de la semana (0-6). Si la entrada no es válida, vuelve a solicitarla
        // @todo MODIFICAR PARA DEVOLVER EL DÍA DE LA SEMANA LEÍDO
    }

    public static int diaSemanaAPosicion(String dia) {
            if (dia == null || dia.length() !=1){
                return -1;
            }
            String[] iniciales = {"L", "M", "X", "J", "V", "S", "D"};
            String diaUpper = dia.toUpperCase();
            int resultado = -1;
            for (int i = 0; i < iniciales.length; i++){
                if (iniciales[i].equals(diaUpper)){
                    resultado = i;
                }
            }
        // Devuelve la posición de un día de la semana (L, M, X, J, V, S, D) dentro de la semana (0-6),
        // o -1 si no es un día válido
        return resultado; // @todo MODIFICAR PARA DEVOLVER LA POSICIÓN DEL DÍA DE LA SEMANA
    }

    public static String posicionADiaSemana(int pos) {





        // Devuelve el día de la semana (Lunes, Martes, Miércoles, Jueves, Viernes, Sábado, Domingo)
        // correspondiente a una posición dentro de la semana (0-6), o "Desconocido" si no es válida
        return null; // @todo MODIFICAR PARA DEVOLVER EL DÍA DE LA SEMANA
    }
}
