import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.charset.StandardCharsets;

public class PlanificadorSemanal {
    private Rutina[] dias;

    public PlanificadorSemanal() {
        dias = new Rutina[7];
        // Inicialización del planificador semanal
    }


    public void agregarEntrenamiento(int dia, Rutina rutina) {
        if(dia >= 0 && dia <= 6){
            dias[dia] = rutina;
        }
        // Planifica una rutina en un día de la semana (0 = lunes ... 6 = domingo)
    }

    @Override
    public String toString() {
        int maxLongitud = 9;
        for (int i = 0; i < this.dias.length; i++) {
            if (this.dias[i] != null) {
                int longitud = this.dias[i].getNombre().length();
                if (longitud > maxLongitud) {
                    maxLongitud = longitud;
                }
            }
        }

        int ancho = maxLongitud + 1;
        StringBuilder separador = new StringBuilder();
        for (int i = 0; i < 7 *(ancho + 1); i++){
            separador.append("-");
        }
        String sep = separador.toString() + "\n";

        StringBuilder cabecera = new StringBuilder();
        for (int i = 0; i < 7; i++){
            String dia = Utilidades.posicionADiaSemana(i);
            cabecera.append(" " + dia);
            for (int j = dia.length(); j < ancho; j++){
                cabecera.append(" ");
            }
        }
        String filaCabecera = cabecera.toString() + "\n";

        StringBuilder rutinas = new StringBuilder();
        for (int i = 0; i < 7; i++) {
            String texto = "";
            if (this.dias[i] != null) {
                texto = this.dias[i].getNombre();
            }
            rutinas.append(" " + texto);
            for (int j = texto.length(); j < ancho; j++) {
                rutinas.append(" ");
            }
        }
        String filaRutinas = rutinas.toString() + "\n";

        String resultado = sep + filaCabecera + sep + filaRutinas + sep + "\n";
        // Devuelve una representación en forma de tabla del planificador semanal
        return resultado; // @todo MODIFICAR PARA DEVOLVER LA CADENA CORRECTA
    }

    public void guardarPlanEnArchivo(String nombreArchivo) throws IOException {
        StringBuilder sb = new StringBuilder();
        for(int i=0; i< this.dias.length; i++){
            String texto;
            if(this.dias[i] != null){
                texto = this.dias[i].getNombre();
            }else{
                texto = "Descanso";
            }
            sb.append(Utilidades.posicionADiaSemana(i) + ": " + texto + "\n");
        }
        Files.writeString(Path.of(nombreArchivo), sb.toString(), StandardCharsets.UTF_8);
        // Guarda el planificador semanal en un archivo de texto
    }
}
