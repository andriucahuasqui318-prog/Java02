import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.charset.StandardCharsets;
import java.util.List;
import com.google.gson.*;

public class Main {
    public static void main(String[] args) {
        try {
            if (args.length != 2) {
                System.out.println("Error: Se requiere el nombre del archivo y su tipo (JSON o TXT)");
                return;
            }

            String nombreArchivo = args[0];
            String tipoArchivo = args[1];

            if (tipoArchivo.equals("TXT")) {
                List<String> datos = Files.readAllLines(Paths.get(nombreArchivo), StandardCharsets.UTF_8);

                int contador = 0;
                for (String linea : datos) {
                    contador++;
                    String[] campos = linea.split(";");

                    String codigo = campos[0];
                    String nombre = campos[1];
                    String laboratorio = campos[2];
                    String precio = campos[3];
                    String cantidad = campos[4];

                    Medicina medicina = new Medicina(codigo, nombre, laboratorio, precio, cantidad);
                    System.out.println(contador + ". Código: " + medicina.getCodigo() +
                            " | Nombre: " + medicina.getNombre() +
                            " | Laboratorio: " + medicina.getLaboratorio() +
                            " | Precio: $" + medicina.getPrecio() +
                            " | Cantidad: " + medicina.getCantidad());
                }
            } else if (tipoArchivo.equals("JSON")) {
                String contenido = new String(Files.readAllBytes(Paths.get(nombreArchivo)), StandardCharsets.UTF_8);
                JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();

                int contador = 0;
                for (JsonElement fila : datos) {
                    contador++;
                    JsonObject campos = fila.getAsJsonObject();

                    String codigo = campos.get("codigo").getAsString();
                    String nombre = campos.get("nombre").getAsString();
                    String laboratorio = campos.get("laboratorio").getAsString();
                    String precio = campos.get("precio").getAsString();
                    String cantidad = campos.get("cantidad").getAsString();

                    Medicina medicina = new Medicina(codigo, nombre, laboratorio, precio, cantidad);
                    System.out.println(contador + ". Código: " + medicina.getCodigo() +
                            " | Nombre: " + medicina.getNombre() +
                            " | Laboratorio: " + medicina.getLaboratorio() +
                            " | Precio: $" + medicina.getPrecio() +
                            " | Cantidad: " + medicina.getCantidad());
                }
            }

        } catch (Exception e) {
            System.out.println("Error al leer los datos del archivo: " + e.getMessage());
        }
    }
}


