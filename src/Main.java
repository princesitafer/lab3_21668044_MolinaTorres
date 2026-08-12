import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static final List<Carta_FernandaMolina_21668044> catalogoCartas = new ArrayList<>();

    public static void main(String[] args) {
        boolean salir = false;
        while (!salir) {
            mostrarMenu();
            int opcion = leerEntero("Ingresa tu opcion:");
            switch (opcion) {
                case 1:
                    crearCartaEnergia();
                    break;
                case 2:
                    crearAtaque();
                    break;
                case 3:
                    crearCartaPokemon();
                    break;
                case 4:
                    crearCartaEntrenador();
                    break;
                case 5:
                    crearMazo();
                    break;
                case 6:
                    barajarMazo();
                    break;
                case 7:
                    listCatalogo();
                    break;
                case 0:
                    salir = true;
                    break;
                default:
                    System.out.println("error");
            }
        }
        System.out.println("bye bye");
    }

    private static void mostrarMenu() {
        System.out.println();
        System.out.println("--------POKEMON TCG-----------");
        System.out.println("1. Crear carta energia        ");
        System.out.println("2. Crear ataque               ");
        System.out.println("3. Crear carta pokemon        ");
        System.out.println("4. Crear carta entrenador     ");
        System.out.println("5. Crear mazo                 ");
        System.out.println("6. barajar mazo               ");
        System.out.println("7. ver catalogo (cartas/ataques/mazos)");
        System.out.println("0. salir");
    }


    private static void crearCartaEnergia() {
        String expansion = leerTexto("expansion: ");
        int numero = leerEntero("numero: ");
        String nombre = leerTexto("tipo de energia:");
        CartaEnergia_FernandaMolina_21668044 carta =
                new CartaEnergia_FernandaMolina_21668044(expansion, numero, nombre);
        catalogoCartas.add(carta);
        System.out.println("carta de energia creada con id " + carta.getId());
    }


    private static void crearAtaque() {
    }

    private static void crearCartaPokemon() {
    }

    private static void crearCartaEntrenador() {
    }

    private static void crearMazo() {
    }

    private static void barajarMazo() {
    }


    private static void listCatalogo() { listarCartas();}

    private static void listarCartas() {
        System.out.println("---cartas creadas---");
        for (Carta_FernandaMolina_21668044 carta : catalogoCartas) {
            System.out.println(carta.getId() + " - " + carta); } }

    //leer entrada
    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String linea = sc.nextLine().trim();
            try {
                return Integer.parseInt(linea);
            } catch (NumberFormatException e) {
                System.out.println("ingrese un nuevamente");
            }}}

    private static String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return sc.nextLine().trim();}}
