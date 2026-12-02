import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.println("===== MI VETERINARIA =====");

        System.out.println("Ingrese el nombre del dueño:");
        String nombreDuenio = entrada.nextLine();

        System.out.println("Ingrese el nombre de la mascota:");
        String nombre = entrada.nextLine();

        System.out.println("Ingrese la especie:");
        String especie = entrada.nextLine();

        System.out.println("Ingrese la raza:");
        String raza = entrada.nextLine();

        System.out.println("Ingrese la edad:");
        int edad = entrada.nextInt();

        System.out.println("===== DATOS REGISTRADOS =====");

        System.out.println("Nombre: " + nombre);
        System.out.println("Especie: " + especie);
        System.out.println("Raza: " + raza);
        System.out.println("Edad: " + edad);

        entrada.close();
    }
}