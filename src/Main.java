public class Main {
    public static void main(String[] args) {

        Listados_FernandaMolina_21668044 listados = new Listados_FernandaMolina_21668044();
        EntradaPlayer_FernandaMolina_21668044 lector = new EntradaPlayer_FernandaMolina_21668044();
        MenuConstructor_FernandaMolina21668044 constructor = new MenuConstructor_FernandaMolina21668044(listados, lector);
        MenuPartida_FernandaMolina_21668044 partida = new MenuPartida_FernandaMolina_21668044(listados, lector);

        boolean salir = false;
        while (!salir) {
            mostrarMenu(partida);
            int opcion = lector.leerEntero("Ingresa tu opcion:");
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

                case 0:
                    salir = true;
                    break;
                default:
                    System.out.println("error");
                    if (!partida.juegoIniciado()) {
                        mostrarMenu(partida);}
            }
        }
        System.out.println("bye bye");
    }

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
        System.out.println("10. Iniciar juego de prueba  (Mazo fuego/rayo VS agua/psiquico) ");
        System.out.println("0. Salir");
    }

    private static void mostrarMenuPartida() {
        System.out.println("       DURANTE LA PARTIDA     ");
        System.out.println("-----------------------------");
        System.out.println("7. Ver catalogo               ");
        System.out.println("9. Mostrar juego              ");
        System.out.println("11. Jugar pokemon basico a la banca");
        System.out.println("12. Cambiar pokemon activo    ");
        System.out.println("13. Pasar turno    ");
        System.out.println("14. Robar 1 carta de la baraja");
        System.out.println("15. Usar carta de energia");
        System.out.println("16. Evolucionar pokemon");
        System.out.println("0. salir");
    }}
