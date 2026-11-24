import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.charset.StandardCharsets;

public class CatalogoDeRutinas {
    private Rutina[] rutinas;
    private int maxRutinasEnCatalogo;
    private int numRutinas;

    public CatalogoDeRutinas(int maxRutinasEnCatalogo) {
        this.maxRutinasEnCatalogo = maxRutinasEnCatalogo;
        this.rutinas = new Rutina[maxRutinasEnCatalogo];
        this.numRutinas = 0;
        // Inicialización del catálogo de rutinas
    }

    public boolean agregarRutina(Rutina rutina) {
        boolean existe = false;
        if (rutina == null) {
            
        } else if (!catalogoCompleto()) {
            this.rutinas[this.numRutinas] = rutina;
            this.numRutinas++;
            existe = true;
        } else
            System.out.println("No se pueden añadir más rutinas.");
        // Añade una rutina al catálogo (si está completo, muestra un mensaje de error)
        return existe; // @todo MODIFICAR PARA DEVOLVER SI SE HA AÑADIDO LA RUTINA
    }

    public Rutina[] buscarRutinaPorNombre(String texto) {
        int contador = 0;
        for (int i = 0; i < this.numRutinas; i++) {
            if (this.rutinas[i].getNombre().toLowerCase().contains(texto.toLowerCase())) {
                contador++;
            }
        }
        Rutina[] resultado = new Rutina[contador];
        int pos = 0;
        for (int i = 0; i < this.numRutinas; i++) {
            if (this.rutinas[i].getNombre().toLowerCase().contains(texto.toLowerCase())) {
                resultado[pos++] = this.rutinas[i];
                pos ++;
            }
        }
        // Busca rutinas cuyo nombre contenga el texto (sin distinguir mayúsculas) y devuelve todas las encontradas
        return resultado; // @todo MODIFICAR PARA DEVOLVER LAS RUTINAS ENCONTRADAS
    }

    public void guardarRutinasEnArchivo(String nombreArchivo) throws IOException {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < this.numRutinas; i++) {
            sb.append(this.rutinas[i].getNombre());
        }
        Files.writeString(Path.of(nombreArchivo), sb.toString(), StandardCharsets.UTF_8);
        // Guarda las rutinas en un archivo de texto
    }

    public void cargarRutinasDeArchivo(String nombreArchivo, int maxEjercicios, int maxEstiramientos) throws IOException {
        try(BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(nombreArchivo), StandardCharsets.UTF_8))){
            String linea;
            Rutina rutina = null;
            boolean leyendoEjercicios = true;
            while((linea = br.readLine()) != null){
                if(linea.isBlank()){
                    
                } else if (rutina == null) {
                    rutina = new Rutina(linea, maxEjercicios, maxEstiramientos);
                    leyendoEjercicios = true;
                } else if (linea.equals("ESTIRAMIENTOS")) {
                    leyendoEjercicios = false;
                } else if (linea.equals("=====")) {
                    agregarRutina(rutina);
                    rutina = null;
                }else{
                    if (leyendoEjercicios) {
                        rutina.agregarEjercicio(linea);
                    }else{
                        rutina.agregarEstiramiento(linea);
                    }
                }
            }
        }// Carga las rutinas desde un archivo de texto y las añade al catálogo
    }

    public boolean catalogoCompleto() {
        boolean completo=false;
        if(this.maxRutinasEnCatalogo==this.numRutinas){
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
