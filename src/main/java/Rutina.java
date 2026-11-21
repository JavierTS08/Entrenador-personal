import java.util.Arrays;

public class Rutina {
    private String nombre;
    private int maxEjercicios;
    private int maxEstiramientos;
    private String[] ejercicios;
    private String[] estiramientos;
    private int numEjercicios;
    private int numEstiramientos;

    public Rutina(String nombre, int maxEjercicios, int maxEstiramientos) {
        this.nombre = nombre;
        this.maxEjercicios = maxEjercicios;
        this.maxEstiramientos = maxEstiramientos;
        this.ejercicios = new String[maxEjercicios];
        this.estiramientos = new String[maxEstiramientos];
        this.numEjercicios = 0;
        this.numEstiramientos = 0;

        // Inicialización de la rutina
    }

    public String getNombre() {
        // Devuelve el nombre de la rutina
        return nombre; // @todo MODIFICAR PARA DEVOLVER EL NOMBRE DE LA RUTINA
    }

    public String[] getEjercicios() {
        // Devuelve los ejercicios de la rutina (array de longitud igual al número de ejercicios actuales)
        return Arrays.copyOf(this.ejercicios, this.numEjercicios); // @todo MODIFICAR PARA DEVOLVER LOS EJERCICIOS DE LA RUTINA
    }

    public String[] getEstiramientos() {
        // Devuelve los estiramientos de la rutina (array de longitud igual al número de estiramientos actuales)
        return Arrays.copyOf(this.estiramientos,this.numEstiramientos); // @todo MODIFICAR PARA DEVOLVER LOS ESTIRAMIENTOS DE LA RUTINA
    }

    public boolean agregarEjercicio(String ejercicio) {
        boolean agregado = false;
        if(ejerciciosCompletos()){
            System.out.println("No se pueden añadir más ejercicios.");
        }else{
            this.ejercicios[this.numEjercicios] = ejercicio;
            this.numEjercicios++;
            agregado = true;
        }
        // Añade un ejercicio a la rutina (si está completa, muestra un mensaje de error)
        return agregado; // @todo MODIFICAR PARA DEVOLVER SI SE HA AÑADIDO EL EJERCICIO
    }

    public boolean agregarEstiramiento(String estiramiento) {
        boolean agregado = false;
        if(estiramientosCompletos()){
            System.out.println("No se pueden añadir más estiramientos.");
        }else{
            this.estiramientos[this.numEstiramientos] = estiramiento;
            this.numEstiramientos++;
            agregado = true;
        }
        // Añade un estiramiento a la rutina (si está completa, muestra un mensaje de error)
        return agregado; // @todo MODIFICAR PARA DEVOLVER SI SE HA AÑADIDO EL ESTIRAMIENTO
    }

    public boolean ejerciciosCompletos() {
        boolean completo = false;
        if(this.maxEjercicios == this.numEjercicios){
            completo=true;
        }
        // Comprueba si la rutina tiene el máximo de ejercicios
        return completo; // @todo MODIFICAR PARA DEVOLVER SI ESTÁN COMPLETOS LOS EJERCICIOS
    }

    public boolean estiramientosCompletos() {
        boolean completo = false;
        if(this.maxEstiramientos == this.numEstiramientos){
            completo=true;
        }
        // Comprueba si la rutina tiene el máximo de estiramientos
        return completo; // @todo MODIFICAR PARA DEVOLVER SI ESTÁN COMPLETOS LOS ESTIRAMIENTOS
    }

    public int numEjercicios() {
        // Devuelve el número de ejercicios de la rutina
        return this.numEjercicios; // @todo MODIFICAR PARA DEVOLVER EL NÚMERO DE EJERCICIOS
    }

    public int numEstiramientos() {
        // Devuelve el número de estiramientos de la rutina
        return this.numEstiramientos; // @todo MODIFICAR PARA DEVOLVER EL NÚMERO DE ESTIRAMIENTOS
    }

    @Override
    public String toString() {
        StringBuilder sb =  new StringBuilder();
        sb.append("Rutina: ").append(nombre).append("\n");
        sb.append("Ejercicios:\n");
        for(int i=0; i<numEjercicios; i++){
            sb.append("- ").append(ejercicios[i]).append("\n");
        }
        sb.append("Estiramientos:\n");
        for(int i=0; i<numEstiramientos; i++){
            sb.append(i+1).append(". ").append(estiramientos[i]).append("\n");
        }
        // Devuelve una representación en forma de cadena de la rutina, para mostrar por pantalla
        return sb.toString(); // @todo MODIFICAR PARA DEVOLVER LA CADENA CORRECTA
    }

    public String toRawString() {
        StringBuilder sb =  new StringBuilder();
        sb.append(nombre).append("\n");
        for(int i=0; i<numEjercicios; i++){
            sb.append(ejercicios[i]).append("\n");
        }
        sb.append("ESTIRAMIENTOS\n");
        for(int i=0; i<numEstiramientos; i++){
            sb.append(estiramientos[i]).append("\n");
        }
        sb.append("=====\n");
        // Devuelve una representación en forma de cadena de la rutina sin formato, para guardar en archivo
        return sb.toString(); // @todo MODIFICAR PARA DEVOLVER LA CADENA CORRECTA
    }

    public int getMaxEjercicios() {
        // Devuelve el máximo de ejercicios permitidos en la rutina
        return this.maxEjercicios; // @todo MODIFICAR PARA DEVOLVER EL MÁXIMO DE EJERCICIOS
    }

    public int getMaxEstiramientos() {
        // Devuelve el máximo de estiramientos permitidos en la rutina
        return this.maxEstiramientos; // @todo MODIFICAR PARA DEVOLVER EL MÁXIMO DE ESTIRAMIENTOS
    }
}
