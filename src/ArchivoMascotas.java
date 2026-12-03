import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class ArchivoMascotas {

    public ArrayList<Mascota> leerMascotas() {

        ArrayList<Mascota> mascotas = new ArrayList<>();

        try (BufferedReader lector = new BufferedReader(
                new FileReader("datos/mascotas.csv"))) {

            // Saltamos el encabezado.
            String linea = lector.readLine();

            // Leemos los registros.
            linea = lector.readLine();

            while (linea != null) {

                if (!linea.trim().isEmpty()) {

                    String[] datos = linea.split(";");

                    if (datos.length == 5) {

                        try {

                            String nombre = datos[0].trim();
                            String especie = datos[1].trim();
                            String raza = datos[2].trim();
                            int edad = Integer.parseInt(datos[3].trim());
                            String nombreDueno = datos[4].trim();

                            if (!nombre.isEmpty() && !especie.isEmpty()
                                    && !raza.isEmpty() && edad >= 0
                                    && !nombreDueno.isEmpty()) {

                                Mascota mascota = new Mascota(
                                        nombre,
                                        especie,
                                        raza,
                                        edad,
                                        nombreDueno
                                );

                                mascotas.add(mascota);

                            } else {
                                System.out.println(
                                    "Registro incompleto o edad inválida: " + linea);
                            }

                        } catch (NumberFormatException e) {

                            System.out.println(
                                "La edad no es un número: " + linea);
                        }

                    } else {

                        System.out.println(
                            "El registro no tiene cinco campos: " + linea);
                    }
                }

                linea = lector.readLine();
            }

        } catch (IOException e) {

            System.out.println(
                "Error al leer el archivo: " + e.getMessage());
        }

        return mascotas;
    }

    public void guardarResultados(
            ArrayList<Mascota> resultados, String nombreArchivo) {

        File carpeta = new File("resultados");

        if (!carpeta.exists()) {
            carpeta.mkdir();
        }

        String ruta = "resultados/" + nombreArchivo;

        try (BufferedWriter escritor = new BufferedWriter(
                new FileWriter(ruta))) {

            for (Mascota mascota : resultados) {

                escritor.write(mascota.toString());
                escritor.newLine();
            }

            System.out.println(
                "Los resultados se guardaron en: " + ruta);

        } catch (IOException e) {

            System.out.println(
                "Error al guardar los resultados: " + e.getMessage());
        }
    }
}