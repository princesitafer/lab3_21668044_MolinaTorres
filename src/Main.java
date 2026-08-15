import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static final List<Carta_FernandaMolina_21668044> catalogoCartas = new ArrayList<>();
    private static final List<Ataque_FernandaMolina_21668044> catalogoAtaques = new ArrayList<>();
    private static final List<Mazo_FernandaMolina_21668044> catalogoMazos = new ArrayList<>();
    private static Juego_FernandaMolina_21668044 juegoActual = null;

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
                case 8:
                    iniciarJuego();
                    break;
                case 9:
                    mostrarJuego();
                    break;
               // case 10: JUEGO CON MAZOS YA HECHOS
                   // iniciarJuegoDemo();
               //     break;
                case 0:
                    salir = true;
                    break;
                default:
                    System.out.println("error");
                    if (juegoActual == null) {
                        mostrarMenu();}
            }
        }
        System.out.println("bye bye");
    }

    private static void mostrarMenu() {
        if (juegoActual != null) {
            return;}
        System.out.println();
        System.out.println("--------POKEMON TCG-----------");
        System.out.println("1. Crear carta energia        ");
        System.out.println("2. Crear ataque               ");
        System.out.println("3. Crear carta pokemon        ");
        System.out.println("4. Crear carta entrenador     ");
        System.out.println("5. Crear mazo                 ");
        System.out.println("6. barajar mazo               ");
        System.out.println("7. ver catalogo (cartas/ataques/mazos)");
        System.out.println("8. iniciar juego              ");
        System.out.println("9. mostrar juego              ");
        System.out.println("0. salir");
    }

    private static void crearCartaEnergia() {
        String expansion = leerTexto("expansion: ");
        int numero = leerEntero("numero: ");
        String nombre = leerTipoEnergia("tipo de energia:");
        CartaEnergia_FernandaMolina_21668044 carta =
                new CartaEnergia_FernandaMolina_21668044(expansion, numero, nombre);
        catalogoCartas.add(carta);
        System.out.println("carta de energia creada con id " + carta.getId());
    }


    private static void crearAtaque() {
            String nombre = leerTexto("Nombre del ataque: ");
            String descripcion = leerTexto("Desc: ");
            int dano = leerEntero("Dano: ");

            List<Ataque_FernandaMolina_21668044.Costo> costo = new ArrayList<>();
            int cantidadPares = leerEntero("costo (1 si tiene): ");
            for (int i = 0; i < cantidadPares; i++) {

                int cantidad = leerEntero("  cantidad: ");
                String tipoEnergia = leerTipoCosto("  tipo de energia: ");
                costo.add(new Ataque_FernandaMolina_21668044.Costo(cantidad, tipoEnergia));
            }
            Efecto_FernandaMolina_21668044 efecto = new EfectoNoefect_FernandaMolina_21668044();
            Ataque_FernandaMolina_21668044 ataque =
                    new Ataque_FernandaMolina_21668044(costo, nombre, descripcion, dano, efecto);
            catalogoAtaques.add(ataque);
            System.out.println("ataque creado con id " + ataque.getId());
    }

    private static void crearCartaPokemon() {
        String expansion = leerTexto("Expansion: ");
        int numero = leerEntero("Numero: ");
        String nombre = leerTexto("Nombre: ");
        String evolucionaDe = leerTextoOVacio("evolucion de: ");
        int ps = leerEntero("PS: ");
        String tipo = leerTipoEnergia("Tipo: ");
        String debilidad = leerTipoEnergiaopc("Debilidad: ");
        String resistencia = leerTipoEnergiaopc("Resistencia: ");
        int costoRetirada = leerEntero("Costo de retirada: ");
        boolean esEX = leerBool("Es EX (s/n): ");

        listarAtaques();
        int idHabilidad = leerEntero("id de la habilidad (-1 si no tiene): ");
        Ataque_FernandaMolina_21668044 habilidad = idHabilidad == -1 ? null : buscarAtaquePorId(idHabilidad);

        int maxAtaques = habilidad == null ? 3 : 2;
        List<Ataque_FernandaMolina_21668044> ataques = new ArrayList<>();

        int cantidadAtaques = leerEntero("cuantos ataques tiene? (maximo " + maxAtaques + "): ");
        for (int i = 0; i < cantidadAtaques && i < maxAtaques; i++) {
            int idAtaque = leerEntero(" id del ataque: ");
            Ataque_FernandaMolina_21668044 ataque = buscarAtaquePorId(idAtaque);
            if (ataque != null) {
                ataques.add(ataque);
            } else {
                System.out.println("error");
            }
        }

        CartaPokemon_FernandaMolina_21668044 carta = new CartaPokemon_FernandaMolina_21668044(
                expansion, numero, nombre, evolucionaDe, ps, tipo, debilidad, resistencia, costoRetirada, esEX, habilidad, ataques);
        catalogoCartas.add(carta);
        System.out.println("carta pokemon creada con id " + carta.getId());
    }

    private static void crearCartaEntrenador() {
        String expansion = leerTexto("expansion: ");
        int numero = leerEntero("num: ");
        String nombre = leerTexto("nombre: ");
        String tipo = leerTexto("tipo (objeto o entrenador): ");
        String texto = leerTextoOVacio("desc: ");

        Efecto_FernandaMolina_21668044 efecto = new EfectoNoefect_FernandaMolina_21668044();
        CartaEntrenador_FernandaMolina_21668044 carta = new CartaEntrenador_FernandaMolina_21668044(expansion, numero, nombre, tipo, texto, efecto);
        catalogoCartas.add(carta);
        System.out.println("carta entrenador creada con id " + carta.getId());
    }

    private static void crearMazo() {
        List<Carta_FernandaMolina_21668044> cartasMazo = new ArrayList<>();
        System.out.println("arme el mazo agregando cartas por id (deben ser 60 cartas).");
        boolean terminado = false;
        while (!terminado) {
            listarCartas();
            int id = leerEntero("id de carta (-1 para terminar): ");
            if (id == -1) {
                terminado = true;
                break;
            }
        Carta_FernandaMolina_21668044 carta = buscarCartaPorId(id);
        if (carta == null) {
            System.out.println("no existe una carta con ese id.");
            continue;
        }
        int cantidad = leerEntero("cuantas copias agregar?: ");
        for (int i = 0; i < cantidad; i++) {
            cartasMazo.add(carta); }
        System.out.println("construyendo mazo: " + cartasMazo.size() + "/60 cartas.");}

    Mazo_FernandaMolina_21668044 mazo = Mazo_FernandaMolina_21668044.crear(cartasMazo);
        if(mazo ==null) {
            System.out.println("mazo invalido, no es posible crearlo");
            return;}
            catalogoMazos.add(mazo);
            System.out.println("mazo creado con id "+mazo.getId());}

    private static void barajarMazo() {
        listarMazos();
        int id = leerEntero("id del mazo a barajar: ");
        Mazo_FernandaMolina_21668044 mazo = buscarMazoPorId(id);
        if (mazo == null) {
            System.out.println("no existe un mazo id:" + id );return;}
        mazo.barajar();
        System.out.println("mazo " + id + " barajado.");
    }

    private static void listCatalogo() { listarCartas(); listarAtaques(); listarMazos();}

    private static void listarCartas() {
        System.out.println("---cartas creadas---");
        for (Carta_FernandaMolina_21668044 carta : catalogoCartas) {
            System.out.println(carta.getId() + " - " + carta); } }

    private static void listarAtaques() {
        System.out.println("---ataques creadas ---");
        for (Ataque_FernandaMolina_21668044 ataque : catalogoAtaques) {
            System.out.println(ataque.getId() + " - " + ataque + ataque.getCosto()); } }

    private static void listarMazos() {
        System.out.println("---mazos creados---");
        for (Mazo_FernandaMolina_21668044 mazo : catalogoMazos) {
            System.out.println(mazo.getId() + " - " + mazo.tamano() + " cartas"); } }

    private static Ataque_FernandaMolina_21668044 buscarAtaquePorId(int id) {
        for (Ataque_FernandaMolina_21668044 ataque : catalogoAtaques) {
            if (ataque.getId() == id) {
                return ataque; }} return null;}

    private static Carta_FernandaMolina_21668044 buscarCartaPorId(int id) {
        for (Carta_FernandaMolina_21668044 carta : catalogoCartas) {
            if (carta.getId() == id) {
                return carta; }} return null; }

    private static Mazo_FernandaMolina_21668044 buscarMazoPorId(int id) {
        for (Mazo_FernandaMolina_21668044 mazo : catalogoMazos) {
            if (mazo.getId() == id) {
                return mazo; }} return null; }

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
        return sc.nextLine().trim();}

    //caso en que el texto puede ser vacio (el pokemon no tiene habilidad.. etc)
    private static String leerTextoOVacio(String mensaje) {
        String texto = leerTexto(mensaje);
        return texto.isEmpty() ? null : texto;
    }

    //caso de si o no || s/n
    private static boolean leerBool(String mensaje) {
        String texto = leerTexto(mensaje).toLowerCase();
        return texto.equals("s") || texto.equals("si"); //caso de verdadero
    }

    private static String leerTipoEnergia(String mensaje) {
        TipoEnergia_FernandaMolina_21668044[] tipos = TipoEnergia_FernandaMolina_21668044.values();
        System.out.println(mensaje);
        for (int i = 0; i < tipos.length; i++) {
            System.out.println(i + " - " + tipos[i]);}

        int opcion = leerEntero("elige un tipo: ");
        if (opcion < 0 || opcion >= tipos.length) {
            System.out.println("error, se uso " + tipos[0]);
            return tipos[0].toString();
        }
        return tipos[opcion].toString();
    }

    //caso de que no tenga tipo de debilida y/o resistencia
    private static String leerTipoEnergiaopc(String mensaje) {
        TipoEnergia_FernandaMolina_21668044[] tipos = TipoEnergia_FernandaMolina_21668044.values();
        System.out.println(mensaje + " (-1 si no tiene)");
        for (int i = 0; i < tipos.length; i++) {
            System.out.println(i + " - " + tipos[i]);
        }
        int opcion = leerEntero("elige un tipo (-1 si no tiene): ");
        if (opcion < 0 || opcion >= tipos.length) {
            return null;}
        return tipos[opcion].toString();}

    //para costos de un ataque
    private static String leerTipoCosto(String mensaje) {
        TipoEnergia_FernandaMolina_21668044[] tipos = TipoEnergia_FernandaMolina_21668044.values();
        System.out.println(mensaje);
        for (int i = 0; i < tipos.length; i++) {
            System.out.println(i + ": " + tipos[i]);}

        System.out.println(tipos.length + ": Incolora");
        int opcion = leerEntero("elige un tipo: ");

        if (opcion == tipos.length) {return "Incolora";}

        if (opcion < 0 || opcion >= tipos.length) {
            System.out.println("error, se uso Incolora");
            return "Incolora";} return tipos[opcion].toString();}

//Iniciar juego
    private static void iniciarJuego() {
        listarMazos();
        int idMazo1 = leerEntero("id mazo del jugador 1: ");
        int idMazo2 = leerEntero("id mazo del jugador 2: ");
        Mazo_FernandaMolina_21668044 mazo1 = buscarMazoPorId(idMazo1);
        Mazo_FernandaMolina_21668044 mazo2 = buscarMazoPorId(idMazo2);
        if (mazo1 == null || mazo2 == null) {
            System.out.println("no hay un mazo con ese id"); return; }

        juegoActual = Juego_FernandaMolina_21668044.iniciar(mazo1, mazo2);
        System.out.println("juego iniciado, comienza el" + juegoActual.getJugadorActual().getNombre() + "."); }

    private static void mostrarJuego() {
        if (juegoActual == null) {
            System.out.println("no hay un juego iniciado");
            return;}
        System.out.println(juegoActual.mostrarJuego());
        }}
