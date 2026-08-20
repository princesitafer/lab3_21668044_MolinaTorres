/**
 *Clase principal del programa, es la representacion visual del menu para que los
 * jugadores decidan que accionar.
 * Se le pide constantemente que elija que opcion tomar y va ejecutandose segun corresponda
 * Contando con un menu general (para crear cartas, mazos, ataques) y el menu dentro del juego
 */
public class Main {

    /**
     * Metodo que inicializa los registros, lector de entrada, constructor de instancias.
     * A traves de un bucle while infinito (hasta que el jugador decida salir) toma/lee la accion que
     * desea el jugador y se redirige al metodo correspondiente atraves de "switch"
     * @param args
     */
    public static void main(String[] args) {
        Listados_FernandaMolina_21668044 listados = new Listados_FernandaMolina_21668044();
        EntradaPlayer_FernandaMolina_21668044 lector = new EntradaPlayer_FernandaMolina_21668044();
        MenuConstructor_FernandaMolina21668044 constructor = new MenuConstructor_FernandaMolina21668044(listados, lector);
        MenuPartida_FernandaMolina_21668044 partida = new MenuPartida_FernandaMolina_21668044(listados, lector);

        boolean salir = false;
        while (!salir) {
            mostrarMenu(partida);
            int opcion = lector.leerEntero("Ingresa tu opcion:");

            //EVITA BUGS QUE CORROMPIAN EL JUEGO, COMO USAR LA OPCION 10 EN UN JUEGO YA INICIADO
            boolean opcionValida;
            if (partida.juegoIniciado()) {
                opcionValida = (opcion == 9 || opcion == 11 || opcion == 12 || opcion == 13 || opcion == 14 ||
                                opcion == 15 || opcion == 16 || opcion == 17 || opcion == 18 || opcion == 19
                                || opcion == 20 || opcion == 0);
            } else {
                opcionValida = (opcion == 1 || opcion == 2 || opcion == 3 || opcion == 4 || opcion == 5
                        || opcion == 6 || opcion == 7 || opcion == 8 || opcion == 9 || opcion == 10
                        || opcion == 22 || opcion == 0);
            }
            if (!opcionValida) {
                System.out.println("Opcion no disponible a estas alturas...");
                continue;
            }
            switch (opcion) {
                case 1:
                    constructor.crearCartaEnergia();
                    break;
                case 2:
                    constructor.crearAtaque();
                    break;
                case 3:
                    constructor.crearCartaPokemon();
                    break;
                case 4:
                    constructor.crearCartaEntrenador();
                    break;
                case 5:
                    constructor.crearMazo();
                    break;
                case 6:
                    constructor.barajarMazo();
                    break;
                case 7:
                    listados.listCatalogo();
                    break;
                case 8:
                    partida.iniciarJuego();
                    break;
                case 9:
                    partida.mostrarJuego();
                    break;
                case 10:
                    partida.iniciarJuegoPrueba();
                    break;
                case 11:
                    partida.jugarABanca();
                    break;
                case 12:
                    partida.cambiarPokemonActivo();
                    break;
                case 13:
                    partida.pasarTurno();
                    break;
                case 14:
                    partida.robaCarta();
                    break;
                case 15:
                    partida.usarCartaEnergia();
                    break;
                case 16:
                    partida.evolucionarPokemon();
                    break;
                case 17:
                    partida.usarCartaEntrenador();
                    break;
                case 18:
                    partida.usarHabilidadPokemon();
                    break;
                case 19:
                    partida.usarAtaquePokemon();
                    break;
                case 20:
                    partida.ModoVersusCPU();
                    break;
                case 0:
                    salir = true;
                    break;
                default:
                    System.out.println("ERROR");
                    if (!partida.juegoIniciado()) {
                        mostrarMenu(partida);}
            }
        }
        System.out.println("BYE BYE ");
        System.out.println("⡐⢂⠲⡐⢢⢀⠂⡔⠠⠒⡄⢃⡒⠔⡂⠖⡐⢆⠒⡔⢂⠲⡐⢂⠖⡐⢢⠒⡰⢂⡈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿\n" +
                "⠰⡉⢆⢡⠃⣄⠣⢀⠣⠄⢘⡡⠘⡄⢣⢘⠰⣈⠒⡌⡘⠤⡑⢊⠔⡉⢆⠱⢠⠃⡄⣹⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣻⡽⣯⠟\n" +
                "⢂⠱⡈⠆⣸⢆⠡⢂⠒⣈⠐⡄⢋⠔⡡⢊⠔⢢⠑⡄⢃⡒⢡⠊⡔⢡⠊⡔⢡⠊⡔⢙⣿⣿⣿⣿⣿⣿⣿⣿⣟⣯⢿⡽⢧⢋\n" +
                "⡈⢆⡑⢲⢻⣌⡳⣌⢶⣠⢃⠘⠤⢊⠔⡡⢊⠤⢃⠜⡰⢈⠆⡱⢈⠆⡱⢈⠆⡱⢈⠜⣿⣿⣿⣿⣿⣿⣿⣿⢯⣟⣯⣟⡯⢆\n" +
                "⡐⢂⠀⡀⠁⢚⠿⣽⣻⢾⣭⠎⡐⢣⠘⡄⢣⠘⡄⢎⠰⡁⢎⠰⡁⢎⠰⡁⢎⠰⡁⠆⢿⡿⣿⣿⣿⣿⡿⣯⣿⣻⢾⣽⣛⡆\n" +
                "⡘⢄⣀⠀⠸⣿⣿⣶⣭⡛⢾⣓⠈⢆⠱⡈⢆⠱⡈⢆⠱⡈⢆⠱⡈⢆⠱⡈⢆⠱⣈⠱⡘⠿⡽⢻⡞⣷⢻⢯⠷⣟⠿⠾⠝⠂\n" +
                "⠌⣸⣿⢿⡄⢻⣿⣿⣿⣿⣷⣦⣉⠢⡑⢌⠢⡑⢌⠢⡑⢌⠢⡑⢌⠢⡑⢌⠢⡑⠤⢃⠄⠰⢀⠃⡐⠠⠂⣀⣢⣴⣶⣿⡇⠀\n" +
                "⢲⣿⢯⣟⣷⡘⣿⣿⣿⣿⣿⣿⣿⣷⣮⡀⢇⡘⢄⠣⡘⢄⠣⡘⢄⠣⡘⢢⢑⡘⡰⢉⠜⠀⡌⣤⣴⣶⣿⣿⣿⣿⣿⣿⠇⠀\n" +
                "⣿⢯⣟⡿⣞⠳⡘⢿⣿⣿⣿⣿⣿⣿⣿⣿⣦⡘⠄⢣⣜⣀⣃⣘⣂⣡⣑⣂⣈⢐⣁⣎⣶⣷⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠀⡐\n" +
                "⣿⢯⡿⣽⢏⢣⠐⡈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠏⣀⠔⡠\n" +
                "⠌⢋⡙⠤⠋⢄⠃⠤⠁⠙⢿⣿⡿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠟⣡⣾⢯⣟⡔\n" +
                "⠀⠂⠀⠄⢁⠂⠌⠤⢁⠂⠀⢡⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣯⡻⢋⣥⣾⡿⣯⣟⡾⡐\n" +
                "⠀⠀⠀⠀⠀⡈⠰⢈⠆⡘⢠⣿⣿⣿⣿⡿⠛⠿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠛⢿⣿⣿⣿⣿⣿⣷⡜⢯⣷⣻⢷⡻⣜⠡\n" +
                "⠀⠀⠀⠀⠀⢀⠡⢊⠔⣉⣾⣿⣿⣿⣿⠘⠛⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠘⠟⠀⣿⣿⣿⣿⣿⣿⣿⡨⢓⡹⢎⡱⢌⠡\n" +
                "⠀⠀⠀⠀⠀⠀⠂⠥⡚⣼⣿⣿⣿⣿⣿⣶⣤⣾⣿⣿⣿⡿⠿⣿⣿⣿⣿⣿⣿⣷⣤⣶⣿⣿⣿⣿⣿⣿⣿⣇⠡⠒⢄⠒⡨⠐\n" +
                "⠀⠀⠀⠀⠀⠠⡉⢦⢡⡿⢟⡻⠟⠿⣿⣿⣿⣿⣿⣿⣿⣷⣤⣾⣿⣿⣿⣿⣿⣿⣿⣿⡿⢟⢻⡛⢻⣿⣿⣿⡄⢡⠊⠤⡑⠌\n" +
                "⢀⡄⣄⢢⣌⡵⣜⣮⢹⣡⠚⣔⢋⢎⣹⣿⣿⣿⣿⣿⣿⡿⠿⠿⠿⢿⣿⣿⣿⣿⣿⣿⠔⣊⠦⣍⢣⢾⣿⣿⡧⢮⣝⣲⢡⢊\n" +
                "⣾⣼⣞⡷⣾⣽⣻⢾⣸⣷⣼⣬⣷⣴⣿⣿⣿⣿⣿⣿⡏⣾⣿⣿⣿⣷⢹⣿⣿⣿⣿⣿⣲⣩⣶⣬⣶⣾⣿⣿⣿⠾⣽⣳⣏⠆\n" +
                "⣿⢾⣽⣻⢷⣯⣟⣯⣧⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣙⣿⠿⡿⣏⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣶⣿⣳⢿⡌\n" +
                "⣿⢯⣷⢿⣻⡾⣽⣳⣯⢧⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣧⣾⣽⡻⡔\n" +
                "⣟⡿⣞⣯⢷⣻⣽⣳⢯⡟⣇⣻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠓⣯⠳⠌\n" +
                "⠸⢹⠙⡎⢏⠳⢍⠫⡙⡜⢄⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣆⠣⡙⡐");

    }

    /**
     * Revisa si se ha iniciado un juego, si es asi se muestra el menu de partida (para tomar decisiones
     * dentro del juego iniciado), o en caso contrario, se muestra el menu general (para crear instancias)
     * @param partida objeto partida
     */
    private static void mostrarMenu(MenuPartida_FernandaMolina_21668044 partida) {
        if (partida.juegoIniciado()) {
            mostrarMenuPartida();
        } else {
            mostrarMenuGeneral();}}

    private static void mostrarMenuGeneral() {
        System.out.println();
        System.out.println("---------POKEMON TCG---------");
        System.out.println("1. Crear carta energia        ");
        System.out.println("2. Crear ataque               ");
        System.out.println("3. Crear carta pokemon        ");
        System.out.println("4. Crear carta entrenador     ");
        System.out.println("5. Crear mazo                 ");
        System.out.println("6. Barajar mazo               ");
        System.out.println("7. Ver catalogo (cartas/ataques/mazos)");
        System.out.println("8. Iniciar juego              ");
        System.out.println("9. Mostrar juego              ");
        System.out.println("10. Iniciar juego de prueba  (Mazos: fuego/rayo VS agua/psiquico) ");
        System.out.println("0. Salir");
    }

    private static void mostrarMenuPartida() {
        System.out.println("       DURANTE LA PARTIDA     ");
        System.out.println("-----------------------------");
        System.out.println("9. Mostrar juego              ");
        System.out.println("11. Jugar pokemon basico a la banca");
        System.out.println("12. Cambiar pokemon activo    ");
        System.out.println("13. Pasar turno    ");
        System.out.println("14. Robar 1 carta de la baraja");
        System.out.println("15. Usar carta de energia");
        System.out.println("16. Evolucionar pokemon");
        System.out.println("17. UsarCartaEntrenador");
        System.out.println("18. UsarHabilidadPokemon");
        System.out.println("19. UsarAtaquePokemon");
        System.out.println("20. Activar/Desactivar modo Vs CPU");
        System.out.println("0. Salir");
    }}
