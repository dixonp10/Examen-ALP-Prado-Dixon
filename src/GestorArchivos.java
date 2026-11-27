import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class GestorArchivos {
    private static final String RUTA_CARPETA = "datos";
    private static final String RUTA_ARCHIVO = "datos/estudiantes.txt";

    public static void guardarRegistros(ArrayList<Estudiante> estudiantes) {
        File carpeta = new File(RUTA_CARPETA);
        if (!carpeta.exists()) {
            carpeta.mkdirs();
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(RUTA_ARCHIVO, false))) {
            for (Estudiante e : estudiantes) {
                int[] n = e.getNotas();
                // Formato obligatorio: E001; Ana Torres; 15;18;12
                String linea = e.getCodigo() + "; " + e.getNombre() + "; " + n[0] + ";" + n[1] + ";" + n[2];
                bw.write(linea);
                bw.newLine();
            }
            System.out.println("Registros guardados correctamente en " + RUTA_ARCHIVO);
        } catch (IOException ex) {
            System.out.println("Error al guardar el archivo: " + ex.getMessage());
        }
    }

    public static ArrayList<Estudiante> cargarRegistros() {
        ArrayList<Estudiante> lista = new ArrayList<>();
        File archivo = new File(RUTA_ARCHIVO);

        if (!archivo.exists()) {
            System.out.println("Aviso: No existe archivo previo (" + RUTA_ARCHIVO + "). Se iniciara una lista vacia.");
            return lista;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) {
                    continue;
                }
                String[] partes = linea.split(";");
                if (partes.length == 5) {
                    String codigo = partes[0].trim();
                    String nombre = partes[1].trim();
                    int n1 = Integer.parseInt(partes[2].trim());
                    int n2 = Integer.parseInt(partes[3].trim());
                    int n3 = Integer.parseInt(partes[4].trim());

                    int[] notas = {n1, n2, n3};
                    lista.add(new Estudiante(codigo, nombre, notas));
                }
            }
            System.out.println("Se cargaron " + lista.size() + " registros desde " + RUTA_ARCHIVO);
        } catch (IOException | NumberFormatException ex) {
            System.out.println("Error al leer o convertir datos del archivo: " + ex.getMessage());
        }

        return lista;
    }
}
