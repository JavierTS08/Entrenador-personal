import java.io.IOException;

public class CatalogoDeRutinas {
    private Rutina[] rutinas;
    private int maxRutinasEnCAtalogo;
    private int numRutinas;

    public CatalogoDeRutinas(int maxRutinasEnCatalogo) {
        this.maxRutinasEnCAtalogo = maxRutinasEnCatalogo;
        this.rutinas = new Rutina[maxRutinasEnCAtalogo];
        this.numRutinas = 0;
        // Inicialización del catálogo de rutinas
    }

    public boolean agregarRutina(Rutina rutina) {
        // Añade una rutina al catálogo (si está completo, muestra un mensaje de error)
        return false; // @todo MODIFICAR PARA DEVOLVER SI SE HA AÑADIDO LA RUTINA
    }

    public Rutina[] buscarRutinaPorNombre(String texto) {
        // Busca rutinas cuyo nombre contenga el texto (sin distinguir mayúsculas) y devuelve todas las encontradas
        return null; // @todo MODIFICAR PARA DEVOLVER LAS RUTINAS ENCONTRADAS
    }

    public void guardarRutinasEnArchivo(String nombreArchivo) throws IOException {
        // Guarda las rutinas en un archivo de texto
    }

    public void cargarRutinasDeArchivo(String nombreArchivo, int maxEjercicios, int maxEstiramientos) throws IOException {
        // Carga las rutinas desde un archivo de texto y las añade al catálogo
    }

    public boolean catalogoCompleto() {
        boolean completo=false;
        if(this.maxRutinasEnCAtalogo==this.numRutinas){
            completo=true;
        }
        // Comprueba si el catálogo de rutinas está completo
        return completo; // @todo MODIFICAR PARA DEVOLVER SI ESTÁ COMPLETO
    }

    public int numRutinas() {
        // Devuelve el número de rutinas en el catálogo
        return this.numRutinas; // @todo MODIFICAR PARA DEVOLVER EL NÚMERO DE RUTINAS
    }

    public void eliminarRutina(Rutina seleccionada) {
        int posicion=-1;
        for(int i=0; i<numRutinas;i++){
            if(rutinas[i]==seleccionada){
                posicion=i;
            }
        }
        if(posicion!=-1){
            for(int i=posicion;i<numRutinas-1;i++){
                rutinas[i]=rutinas[i+1];
            }
            rutinas[numRutinas-1]=null;
            numRutinas--;
        }






        // Elimina una rutina del catálogo
    }
}
