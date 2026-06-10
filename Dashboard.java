import java.util.ArrayList;

public class Dashboard {

    public void analizarDatos(ArrayList<ReporteEventos> historial) {
        int conteoMovimientos = 0;
        int conteoAccesosValidos = 0;
        int conteoIntentosFallidos = 0;
        int conteoBloqueos = 0;

        // Clasificamos y contamos cada evento de la lista
        for (ReporteEventos evento : historial) {
            String tipo = evento.getTipoEvento();

            if (tipo.equalsIgnoreCase("Movimiento")) {
                conteoMovimientos++;
            } else if (tipo.equalsIgnoreCase("Acceso Permitido")) {
                conteoAccesosValidos++;
            } else if (tipo.equalsIgnoreCase("Intento Fallido")) {
                conteoIntentosFallidos++;
            } else if (tipo.equalsIgnoreCase("Bloqueo")) {
                conteoBloqueos++;
            }
        }

        // Llamamos al código que genera el archivo visual
        GeneradorHTML creadorWeb = new GeneradorHTML();
        creadorWeb.crearReporteSeguridad(conteoAccesosValidos, conteoIntentosFallidos, conteoMovimientos, conteoBloqueos, historial);
    }
}