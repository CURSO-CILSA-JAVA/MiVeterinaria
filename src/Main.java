public class Main {

    public static void main(String[] args) {

        Mascota mascota1 = new Mascota("Toby", "Perro", "Labrador", 4);

        mascota1.mostrarDatos();

   
        System.out.println("Nombre consultado: " + mascota1.getNombre());
        System.out.println("Edad consultada: " + mascota1.getEdad());
    }
 }