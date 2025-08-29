import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    private static final Scanner in = new Scanner(System.in);

    private static final ArrayList<Duenio> indiceDuenios = new ArrayList<>();
    private static final ArrayList<Mascota> indiceMascotas = new ArrayList<>();

    public static void main(String[] args) {
        Controller controller = new Controller();
        boolean seguir = true;

        while (seguir) {
            System.out.println("\n Veterinaria");
            System.out.println("1) Registrar dueño");
            System.out.println("2) Registrar mascota");
            System.out.println("3) Registrar consulta");
            System.out.println("4) Ver consultas de una mascota");
            System.out.println("5) Mascota con mas consultas");
            System.out.println("0) Salir");
            System.out.print("Elige una opcion: ");

            int op = leerEntero();
            switch (op) {
                case 1:
                    registrarDuenio(controller);
                    break;
                case 2:
                    registrarMascota(controller);
                    break;
                case 3:
                    registrarConsulta(controller);
                    break;
                case 4:
                    verConsultasDeMascota(controller);
                    break;
                case 5:
                    mostrarMascotaMasConsultas(controller);
                    break;
                case 0:
                    seguir = false;
                    break;
                default:
                    System.out.println("Opcion invalida.");
            }
        }
        System.out.println("Adios :)");
    }

    private static void registrarDuenio(Controller controller) {
        System.out.println("\n Registrar dueño");
        System.out.print("Nombre: ");
        String nombre = leerLineaNoVacia();
        System.out.print("Telefono: ");
        String telefono = leerLineaNoVacia();

        Duenio d = new Duenio(telefono, null, nombre);
        controller.agregarduenio(d);
        indiceDuenios.add(d);

        System.out.println("Duenio registrado: " + d.getnombre());
    }

    private static void registrarMascota(Controller controller) {
        System.out.println("\n Registrar mascota");
        if (indiceDuenios.isEmpty()) {
            System.out.println("Primero debes registrar al menos un duenio.");
            return;
        }

        System.out.print("Nombre de la mascota: ");
        String nombre = leerLineaNoVacia();
        System.out.print("Especie: ");
        String especie = leerLineaNoVacia();
        System.out.print("Raza: ");
        String raza = leerLineaNoVacia();
        System.out.print("Edad (entero): ");
        int edad = leerEntero();


        System.out.print("Nombre del duenio: ");
        String nombreDuenio = leerLineaNoVacia();
        Duenio duenio = buscarDuenioPorNombre(nombreDuenio);

        if (duenio == null) {
            System.out.println("No se encontro ese dueño. Cancela registro.");
            return;
        }

        Mascota m = new Mascota(nombre, especie, raza, edad, duenio, null);
        controller.agregarmascota(m);
        indiceMascotas.add(m);

        System.out.println("Mascota registrada: " + m.getnombre() + " (duenio: " + duenio.getnombre() + ")");
    }

    private static void registrarConsulta(Controller controller) {
        System.out.println("\n Registrar consulta");
        if (indiceMascotas.isEmpty()) {
            System.out.println("Se debes registrar al menos una mascota.");
            return;
        }

        System.out.print("Nombre de la mascota: ");
        String nombreMascota = leerLineaNoVacia();
        Mascota paciente = buscarMascotaPorNombre(nombreMascota);

        if (paciente == null) {
            System.out.println("No se encontro esa mascota. Cancela registro.");
            return;
        }

        System.out.print("Fecha DD/MM/AAAA: ");
        String fecha = leerLineaNoVacia();
        System.out.print("Motivo: ");
        String motivo = leerLineaNoVacia();
        System.out.print("Tratamiento: ");
        String tratamiento = leerLineaNoVacia();

        Consulta c = new Consulta(paciente, fecha, motivo, tratamiento);
        controller.agregarconsulta(c);

        System.out.println("Consulta registrada para " + paciente.getnombre() + " el " + fecha + ".");
    }

    private static void verConsultasDeMascota(Controller controller) {
        System.out.println("\n Consultas de una mascota");
        if (indiceMascotas.isEmpty()) {
            System.out.println("No hay mascotas registradas.");
            return;
        }

        System.out.print("Nombre de la mascota: ");
        String nombreMascota = leerLineaNoVacia();
        Mascota m = buscarMascotaPorNombre(nombreMascota);
        if (m == null) {
            System.out.println("No se encontro esa mascota.");
            return;
        }

        ArrayList<Consulta> historial = controller.get_consultas_mascota(m);
        if (historial.isEmpty()) {
            System.out.println("La mascota no tiene consultas registradas.");
            return;
        }

        System.out.println("Historial de " + m.getnombre() + ":");
        for (int i = 0; i < historial.size(); i++) {
            Consulta c = historial.get(i);
            System.out.println((i + 1) + ") " +
                    " Fecha: " + c.getfecha() +
                    "Motivo: " + c.getmotivo() +
                    "Tratamiento: " + c.gettratamiento());
        }
    }

    private static void mostrarMascotaMasConsultas(Controller controller) {
        System.out.println("\nMascota con mas consultas --");
        Mascota top = controller.mascota_mas_consultas();
        if (top == null) {
            System.out.println("No hay mascotas registradas.");
            return;
        }
        int total = (top.getconsultas() == null) ? 0 : top.getconsultas().size();
        System.out.println("Mascota: " + top.getnombre() + " | Total de consultas: " + total);
    }

    private static int leerEntero() {
        while (true) {
            String s = in.nextLine().trim();
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.print("Ingresa un numero entero: ");
            }
        }
    }

    private static String leerLineaNoVacia() {
        while (true) {
            String s = in.nextLine().trim();
            if (!s.isEmpty()) return s;
            System.out.print("No puede estar vacio. Intenta de nuevo: ");
        }
    }

    private static Duenio buscarDuenioPorNombre(String nombre) {
        for (Duenio d : indiceDuenios) {
            if (d.getnombre().equalsIgnoreCase(nombre)) return d;
        }
        return null;
    }

    private static Mascota buscarMascotaPorNombre(String nombre) {
        for (Mascota m : indiceMascotas) {
            if (m.getnombre().equalsIgnoreCase(nombre)) return m;
        }
        return null;
    }
}
