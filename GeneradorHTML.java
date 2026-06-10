import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;


public class GeneradorHTML {

    // Método principal que recibe los datos calculados por el Dashboard y la lista de eventos
    public void crearReporteSeguridad(int accesosPermitidos, int intentosFallidos, int movimientos, int bloqueos, ArrayList<ReporteEventos> historial) {
        
        String nombreArchivo = "reporte_accesos.html";

        try {
            FileWriter escritor = new FileWriter(nombreArchivo);

            // 1. Estructura inicial del HTML y diseño CSS (Sin frameworks, puro código nativo)
            escritor.write("<!DOCTYPE html>\n<html lang='es'>\n<head>\n");
            escritor.write("<meta charset='UTF-8'>\n");
            escritor.write("<title>Panel de Control - Acceso Físico</title>\n");
            escritor.write("<style>\n");
            escritor.write("  body { font-family: 'Segoe UI', Arial, sans-serif; margin: 40px; background-color: #f4f6f9; color: #333; }\n");
            escritor.write("  h1, h2 { color: #2c3e50; }\n");
            escritor.write("  .contenedor-tarjetas { display: flex; gap: 20px; margin-bottom: 30px; }\n");
            escritor.write("  .tarjeta { background: white; padding: 20px; border-radius: 8px; box-shadow: 0 2px 4px rgba(0,0,0,0.05); flex: 1; text-align: center; border-top: 4px solid #34495e; }\n");
            escritor.write("  .tarjeta h3 { margin: 0; color: #7f8c8d; font-size: 14px; text-transform: uppercase; }\n");
            escritor.write("  .tarjeta p { margin: 10px 0 0 0; font-size: 28px; font-weight: bold; color: #2c3e50; }\n");
            escritor.write("  table { width: 100%; border-collapse: collapse; background: white; border-radius: 8px; overflow: hidden; box-shadow: 0 2px 4px rgba(0,0,0,0.05); }\n");
            escritor.write("  th, td { padding: 12px 15px; text-align: left; border-bottom: 1px solid #eee; }\n");
            escritor.write("  th { background-color: #2c3e50; color: white; font-weight: 600; }\n");
            escritor.write("  tr:hover { background-color: #f9f9f9; }\n");
            escritor.write("</style>\n</head>\n<body>\n");

            // 2. Encabezado principal del Dashboard
            escritor.write("<h1>Sistema de Control de Acceso Físico</h1>\n");
            escritor.write("<p style='color: #7f8c8d;'>Reporte automatizado de monitoreo y seguridad perimetral.</p>\n");
            escritor.write("<hr style='border: 0; border-top: 1px solid #dcdde1; margin-bottom: 30px;'>\n");

            // 3. Bloque de Estadísticas Visuales (Tarjetas superiores)
            escritor.write("<h2>Estadísticas Generales del Sistema</h2>\n");
            escritor.write("<div class='contenedor-tarjetas'>\n");
            escritor.write("  <div class='tarjeta' style='border-top-color: #2ecc71;'><h3>Accesos Permitidos</h3><p>" + accesosPermitidos + "</p></div>\n");
            escritor.write("  <div class='tarjeta' style='border-top-color: #e67e22;'><h3>Intentos Fallidos</h3><p>" + intentosFallidos + "</p></div>\n");
            escritor.write("  <div class='tarjeta' style='border-top-color: #3498db;'><h3>Movimientos Detectados</h3><p>" + movimientos + "</p></div>\n");
            escritor.write("  <div class='tarjeta' style='border-top-color: #e74c3c;'><h3>Bloqueos</h3><p>" + bloqueos + "</p></div>\n");
            escritor.write("</div>\n");

            // 4. Estructura de la Tabla de Historial
            escritor.write("<h2>Historial de Eventos</h2>\n");
            escritor.write("<table>\n");
            escritor.write("  <thead>\n");
            escritor.write("    <tr>\n");
            escritor.write("      <th>Tipo de Evento</th>\n");
            escritor.write("      <th>Fecha</th>\n");
            escritor.write("      <th>Hora</th>\n");
            escritor.write("      <th>Descripción / Detalle</th>\n");
            escritor.write("    </tr>\n");
            escritor.write("  </thead>\n");
            escritor.write("  <tbody>\n");

            // 5. Ciclo para dibujar las filas de la tabla leyendo los datos recibidos
            for (ReporteEventos evento : historial) {
                escritor.write("    <tr>\n");
                escritor.write("      <td><b>" + evento.getTipoEvento() + "</b></td>\n");
                escritor.write("      <td>" + evento.getFecha() + "</td>\n");
                escritor.write("      <td>" + evento.getHora() + "</td>\n");
                escritor.write("      <td>" + evento.getDetalle() + "</td>\n");
                escritor.write("    </tr>\n");
            }

            escritor.write("  </tbody>\n");
            escritor.write("</table>\n");

            // 6. Cierre de etiquetas HTML y guardado del archivo
            escritor.write("</body>\n</html>\n");
            escritor.close();

            System.out.println("[ÉXITO] Archivo HTML generado correctamente por el Equipo 4.");

        } catch (IOException e) {
            System.out.println("[ERROR] No se pudo escribir el archivo HTML.");
            e.printStackTrace();
        }
    }
}