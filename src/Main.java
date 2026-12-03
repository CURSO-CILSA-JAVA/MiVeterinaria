import java.util.ArrayList;
import java.util.Scanner;
import java.text.Normalizer;

public class Main {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        ArchivoMascotas archivo = new ArchivoMascotas();
        ArrayList<Mascota> mascotas = archivo.leerMascotas();

        System.out.println("================================");
        System.out.println("       MI VETERINARIA");
        System.out.println("================================");

        if (mascotas.isEmpty()) {
            System.out.println("No hay mascotas cargadas.");
        } else {
            System.out.println("Se cargaron " + mascotas.size() + " mascotas.");
        }

        int opcion = 0;

        while (opcion != 5) {

            System.out.println("\n----- MENÚ PRINCIPAL -----");
            System.out.println("1. Buscar mascotas por especie");
            System.out.println("2. Buscar mascotas por raza");
            System.out.println("3. Buscar mascotas por dueño");
            System.out.println("4. Listar todas las mascotas");
            System.out.println("5. Salir");
            System.out.print("Elegí una opción: ");

            String entrada = teclado.nextLine();

            try {

                opcion = Integer.parseInt(entrada);

                switch (opcion) {

                    case 1:
                        buscarPorEspecie(mascotas, teclado, archivo);
                        break;

                    case 2:
                        buscarPorRaza(mascotas, teclado, archivo);
                        break;

                    case 3:
                        buscarPorDueno(mascotas, teclado, archivo);
                        break;

                    case 4:
                        listarMascotas(mascotas);
                        break;

                    case 5:
                        System.out.println("Gracias por usar Mi Veterinaria.");
                        break;

                    default:
                        System.out.println("Opción inválida. Elegí una opción del 1 al 5.");
                }

            } catch (NumberFormatException e) {

                System.out.println("Tenés que ingresar un número.");
            }
        }

        teclado.close();
    }

    public static void buscarPorEspecie(
            ArrayList<Mascota> mascotas,
            Scanner teclado,
            ArchivoMascotas archivo) {

        System.out.print("Ingresá la especie que querés buscar: ");
        String especieBuscada = teclado.nextLine().trim();

        if (especieBuscada.isEmpty()) {
            System.out.println("La búsqueda no puede estar vacía.");
            return;
        }

        ArrayList<Mascota> resultados = new ArrayList<>();

        for (Mascota mascota : mascotas) {

            if (mascota.getEspecie().equalsIgnoreCase(especieBuscada)) {
                resultados.add(mascota);
            }
        }

        mostrarResultados(resultados);

        if (!resultados.isEmpty()) {
            preguntarSiGuarda(
                    resultados, teclado, archivo,
                    "busqueda_especie_" + prepararNombre(especieBuscada) + ".txt");
        }
    }

    public static void buscarPorRaza(
            ArrayList<Mascota> mascotas,
            Scanner teclado,
            ArchivoMascotas archivo) {

        System.out.print("Ingresá la raza que querés buscar: ");
        String razaBuscada = teclado.nextLine().trim();

        if (razaBuscada.isEmpty()) {
            System.out.println("La búsqueda no puede estar vacía.");
            return;
        }

        ArrayList<Mascota> resultados = new ArrayList<>();

        for (Mascota mascota : mascotas) {

            if (mascota.getRaza().equalsIgnoreCase(razaBuscada)) {
                resultados.add(mascota);
            }
        }

        mostrarResultados(resultados);

        if (!resultados.isEmpty()) {
            preguntarSiGuarda(
                    resultados, teclado, archivo,
                    "busqueda_raza_" + prepararNombre(razaBuscada) + ".txt");
        }
    }

    public static void buscarPorDueno(
            ArrayList<Mascota> mascotas,
            Scanner teclado,
            ArchivoMascotas archivo) {

        System.out.print("Ingresá el nombre y apellido del dueño: ");
        String duenoBuscado = teclado.nextLine().trim();

        if (duenoBuscado.isEmpty()) {
            System.out.println("La búsqueda no puede estar vacía.");
            return;
        }

        ArrayList<Mascota> resultados = new ArrayList<>();

        for (Mascota mascota : mascotas) {

            String nombreDueno = mascota.getNombreDueno();

            String duenoNormalizado = Normalizer.normalize(
                    nombreDueno, Normalizer.Form.NFD)
                    .replaceAll("\\p{M}", "")
                    .toLowerCase();

            String busquedaNormalizada = Normalizer.normalize(
                    duenoBuscado, Normalizer.Form.NFD)
                    .replaceAll("\\p{M}", "")
                    .toLowerCase();

            if (duenoNormalizado.equals(busquedaNormalizada)) {
                resultados.add(mascota);
            }
        }

        mostrarResultados(resultados);

        if (!resultados.isEmpty()) {
            preguntarSiGuarda(
                    resultados,
                    teclado,
                    archivo,
                    "busqueda_dueno_"
                            + prepararNombre(duenoBuscado) + ".txt");
        }
    }

    public static void listarMascotas(ArrayList<Mascota> mascotas) {

        if (mascotas.isEmpty()) {
            System.out.println("No hay mascotas para mostrar.");
            return;
        }

        System.out.println("\n----- LISTADO DE MASCOTAS -----");

        for (Mascota mascota : mascotas) {
            mascota.mostrarDatos();
        }
    }

    public static void mostrarResultados(ArrayList<Mascota> resultados) {

        if (resultados.isEmpty()) {
            System.out.println("No se encontraron mascotas con ese criterio.");
            return;
        }

        System.out.println("\n----- RESULTADOS DE LA BÚSQUEDA -----");

        for (Mascota mascota : resultados) {
            mascota.mostrarDatos();
        }

        System.out.println("Cantidad de resultados: " + resultados.size());
    }

    public static void preguntarSiGuarda(
            ArrayList<Mascota> resultados,
            Scanner teclado,
            ArchivoMascotas archivo,
            String nombreArchivo) {

        System.out.print("¿Querés guardar estos resultados en un archivo? (s/n): ");

        String respuesta = teclado.nextLine().trim();

        if (respuesta.equalsIgnoreCase("s")) {
            archivo.guardarResultados(resultados, nombreArchivo);
        }
    }

    public static String prepararNombre(String texto) {
        return texto.toLowerCase().replace(" ", "_");
    }
}
