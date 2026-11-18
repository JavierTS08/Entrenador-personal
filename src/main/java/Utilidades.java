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
    /**
     *1. Declaración de variables: inicializamos numero a 0 y valido a false para controlar si el número introducido es correcto.
     *
     * 2. Bucle while: utilizamos while (!valido) para repetir la petición mientras el número no sea válido.
     *
     * 3. Lectura por teclado: mostramos el mensaje con System.out.print(mensaje) y recogemos la entrada del usuario mediante teclado.nextLine().
     *
     * 4. Conversión a entero: utilizamos Integer.parseInt(cadena) para convertir el texto introducido en un número entero.
     *
     * 5. Comprobación del rango: comprobamos que el número esté entre el mínimo y el máximo mediante numero >= minimo && numero <= maximo.
     *
     * 6. Control de errores: utilizamos try-catch para evitar que el programa se detenga si el usuario introduce letras, decimales u otros valores que no sean enteros. Si ocurre, vuelve a solicitar el número.
     *
     * 7. Devolución del resultado: cuando el número es válido, el bucle termina y return numero devuelve el número introducido.
     */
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

    public static int leerDiaDeLaSemana(Scanner teclado, String mensaje) {

        // Muestra un mensaje, lee un día de la semana por teclado (L, M, X, J, V, S, D) y devuelve su posición
        // dentro de la semana (0-6). Si la entrada no es válida, vuelve a solicitarla
        return 0; // @todo MODIFICAR PARA DEVOLVER EL DÍA DE LA SEMANA LEÍDO
    }
    /**
     * 1. Comprobación de entradas inválidas: utilizamos if (dia == null || dia.length() != 1) para comprobar que la cadena no sea null y que tenga exactamente un carácter. Si no cumple estas condiciones, devolvemos -1 para indicar que la entrada no es válida.
     *
     * 2. Creación del array: declaramos un array de cadenas llamado iniciales que contiene las iniciales de los siete días de la semana. Cada posición representa un día: 0 para lunes, 1 para martes, 2 para miércoles, etc.
     *
     * 3. Conversión a mayúsculas: utilizamos dia.toUpperCase() para convertir la letra introducida a mayúsculas y así aceptar tanto entradas en mayúsculas como en minúsculas.
     *
     * 4. Inicialización del resultado: creamos la variable resultado y la inicializamos a -1, que será el valor que devolveremos si no encontramos ninguna coincidencia.
     *
     * 5. Búsqueda mediante un bucle for: recorremos el array utilizando for y comparamos cada elemento con la inicial introducida mediante equals(), que permite comparar correctamente el contenido de dos cadenas.
     *
     * 6. Asignación del resultado: si encontramos una coincidencia, guardamos la posición del elemento en la variable resultado. De esta forma, obtenemos el número correspondiente al día de la semana.
     *
     * 7. Devolución del resultado: finalmente, utilizamos return resultado para devolver la posición encontrada o -1 si la inicial introducida no corresponde a ningún día de la semana.
     */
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
