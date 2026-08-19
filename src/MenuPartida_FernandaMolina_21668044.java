import java.util.ArrayList;
import java.util.List;

/**
 * Controla las acciones de {@link Jugador_FernandaMolina_21668044} conectandolo con la
 * logica interna del juego y desplegando textos en la consola para ayudar visualmente a los jugadores
 */
public class MenuPartida_FernandaMolina_21668044 {

    private final Listados_FernandaMolina_21668044 listados;
    private final EntradaPlayer_FernandaMolina_21668044 lector;
    private Juego_FernandaMolina_21668044 juegoActual;

    /**
     * Inicia el menu de la partida
     * @param listados listados para encontrar mazos para comenzar el juego
     * @param lector lee las respuestas del jugador
     */
    public MenuPartida_FernandaMolina_21668044(Listados_FernandaMolina_21668044 listados, EntradaPlayer_FernandaMolina_21668044 lector) {
        this.listados = listados;
        this.lector = lector;
        this.juegoActual = null;
    }

    public boolean juegoIniciado() {
        return juegoActual != null;
    }

    /**
     * Inicia una partida, pide 2 mazos: del jugador1 y jugador 2. Los cuales son mazos ya creados
     */
    public void iniciarJuego() {
        listados.listarMazos();
        int idMazo1 = lector.leerEntero("Id mazo del jugador 1: ");
        int idMazo2 = lector.leerEntero("Id mazo del jugador 2: ");
        Mazo_FernandaMolina_21668044 mazo1 = listados.buscarMazoPorId(idMazo1);
        Mazo_FernandaMolina_21668044 mazo2 = listados.buscarMazoPorId(idMazo2);
        if (mazo1 == null || mazo2 == null) {
            System.out.println("No hay un mazo con ese id");
            return;
        }

        juegoActual = Juego_FernandaMolina_21668044.iniciar(mazo1, mazo2);
        System.out.println("Juego iniciado, comienza el" + juegoActual.getJugadorActual().getNombre() + ".");
        mostrarJuego();
    }

    /**
     * Inicia una partida de prueba. Con 2 mazos ya generados y asignados a cada jugador
     */
    public void iniciarJuegoPrueba() {
        juegoActual = MazoPrueba_FernandaMolina_21668044.crear2mazos(listados);
        System.out.println("Juego de prueba iniciado. comienza el " + juegoActual.getJugadorActual().getNombre() + ".");
        mostrarJuego();
    }

    public void mostrarJuego() {
        if (juegoActual == null) {
            System.out.println("No hay un juego iniciado");
            return;
        }
        System.out.println(juegoActual.mostrarJuego());
    }

    /**
     * Muestra la mano del jugador y solicita un id del pokemon el cual jugador quiere llevar a banca,
     * debe ser un pokemon tipo basico y valida que sea un tipo pokemon y/o este en la mano
     */
    public void jugarABanca() {
        if (juegoActual == null) {
            System.out.println("No hay un juego iniciado"); return;}

        List<Carta_FernandaMolina_21668044> mano = juegoActual.getJugadorActual().getMano();
        System.out.println("--- Mano del " + juegoActual.getJugadorActual().getNombre() + " ---");
        for (Carta_FernandaMolina_21668044 carta : mano) {
            System.out.println(carta.getId() + " - " + carta);
        }

        int id = lector.leerEntero("Id del pokemon basico a jugar a banca: ");
        Carta_FernandaMolina_21668044 carta = null;
        for (Carta_FernandaMolina_21668044 c : mano) {
            if (c.getId() == id) {
                carta = c;
                break; }}
        if (!(carta instanceof CartaPokemon_FernandaMolina_21668044)) {
            System.out.println("Esa carta no es un pokemon (o no esta en tu mano!)"); return;}

        CartaPokemon_FernandaMolina_21668044 cartaPokemon = (CartaPokemon_FernandaMolina_21668044) carta;
        boolean sipp = juegoActual.jugarABanca(cartaPokemon);
        if (sipp) {
            System.out.println(cartaPokemon.getNombre() + " se agrego a la banca.");
            mostrarJuego();
        } else {
            System.out.println("ERROR, eso no va en las reglas");}}

    /**
     *  Inicia la logica para cambiar un pokemon de banca a activo, muestra los disponibles y le pide un id
     *  al jugador para que referencie al pokemon que desea mover
     */
    public void cambiarPokemonActivo() {
        if (juegoActual == null) {
            System.out.println("No hay un juego iniciado");
            return;}

        List<CartaEnJuego_FernandaMolina_21668044> banca = juegoActual.getJugadorActual().getBanca();
        if (banca.isEmpty()) {
            System.out.println("No tienes pokemon en la banca.");
            return;}

        System.out.println("--- Banca del " + juegoActual.getJugadorActual().getNombre() + " ---");
        for (CartaEnJuego_FernandaMolina_21668044 pokemon : banca) {
            System.out.println(pokemon.getId() + " - " + pokemon.getCarta().getNombre());
        }
        int id = lector.leerEntero("ID del pokemon que pasa a activo: ");
        CartaEnJuego_FernandaMolina_21668044 elegido = null;
        for (CartaEnJuego_FernandaMolina_21668044 pokemon : banca) {
            if (pokemon.getId() == id) {
                elegido = pokemon;
                break; }}

        if (elegido == null) {
            System.out.println("No existe ese pokemon en tu banca."); return;}

        boolean sipp = juegoActual.cambiarPokemonActivo(elegido);
        if (sipp) {
            System.out.println(elegido.getCarta().getNombre() + " ahora es el activo.");
            mostrarJuego();} else {
            System.out.println("No se pudo cambiar (energia insuficiente para la retirada).");}
    }

    /**
     * finaliza el turno del jugador actual, actualizando la visualizacion entre jugadores
     */
    public void pasarTurno() {
        if (juegoActual == null) {System.out.println("No hay un juego iniciado...");
            return;}

        juegoActual.pasarTurno();
        System.out.println("Turno pasado. Ahora es el turno del " + juegoActual.getJugadorActual().getNombre() + ".");
        mostrarJuego();
    }

    /**
     * Logica para robar carta.
     * En caso de que sea movimiento valido se le avisa al jugador, en caso de error tambien y se retorna
     * al menu de opciones.
     * Verifica tambien si el juego ha terminado debido a ausencia de cartas en la baraja
     */
    public void robaCarta(){
        if (juegoActual == null) { //caso de error
            System.out.println("No hay un juego iniciado");return;}

        Carta_FernandaMolina_21668044 carta = juegoActual.robaCarta();
        if (juegoActual.Terminado()) { System.out.println(juegoActual.getMensajeFinal()); mostrarJuego(); return;}

        if (carta == null) {System.out.println("Ya hiciste una accion en este turno, no puedes robar."); return;}

        System.out.println("Robaste un/a: " + carta.getNombre()); mostrarJuego();}


    /**
     * Logica para asignarle una carta de energia a un pokemon, revisa la mano del jugador
     * para mostarar las energias disponibles para asignar y luego a los pokemones disponibles a recibir
     * energia. Imprime texto dependiendo el accionar
     */
    public void usarCartaEnergia() {
        if (juegoActual == null) {System.out.println("No hay un juego iniciado."); return;}

        if (juegoActual.EnergiaUsadaEsteTurno()) { System.out.println("Ya usaste una energia este turno."); return;}

        List<Carta_FernandaMolina_21668044> mano = juegoActual.getJugadorActual().getMano();
        List<CartaEnergia_FernandaMolina_21668044> energias = new ArrayList<>();

        System.out.println("--- Energias en mano " + juegoActual.getJugadorActual().getNombre() + " ---");
        for (Carta_FernandaMolina_21668044 carta : mano) {
            if (carta instanceof CartaEnergia_FernandaMolina_21668044) {
                energias.add((CartaEnergia_FernandaMolina_21668044) carta);
                System.out.println(carta.getId() + " - " + carta); } }

        if (energias.isEmpty()) {System.out.println("No tienes cartas de energia en tu mano."); return;}

        int idEnergia = lector.leerEntero("ID de la energia a usar: ");
        CartaEnergia_FernandaMolina_21668044 energia = null;

        for (CartaEnergia_FernandaMolina_21668044 e : energias) {
            if (e.getId() == idEnergia) { energia = e; break; }}

        if (energia == null) {System.out.println("Esa carta no es una energia (o no esta en tu mano)."); return;}

        CartaEnJuego_FernandaMolina_21668044 activo = juegoActual.getJugadorActual().getActivo();
        List<CartaEnJuego_FernandaMolina_21668044> banca = juegoActual.getJugadorActual().getBanca();

        System.out.println("--- Pokemons en mano ---");
        if (activo != null) {System.out.println(activo.getId() + " - " + activo.getCarta().getNombre() + " (activo)"); }

        for (CartaEnJuego_FernandaMolina_21668044 pokemon : banca) { System.out.println(pokemon.getId() + " - " + pokemon.getCarta().getNombre() + " (banca)"); }

        if (activo == null && banca.isEmpty()) { System.out.println("No tienes pokemon en juego."); return;}

        int idPokemon = lector.leerEntero("ID del pokemon al que le agregas la energia: ");
        CartaEnJuego_FernandaMolina_21668044 destino = null;
        if (activo != null && activo.getId() == idPokemon) { destino = activo;}

        else {
            for (CartaEnJuego_FernandaMolina_21668044 pokemon : banca) {
                if (pokemon.getId() == idPokemon) {destino = pokemon; break;}}}

        if (destino == null) { System.out.println("No existe ese pokemon en juego."); return;}

        boolean sipp = juegoActual.usarCartaEnergia(energia, destino);
        if (sipp) {System.out.println(energia.getNombre() + " se agrego a " + destino.getCarta().getNombre() + "."); mostrarJuego();

        } else {System.out.println("No se pudo usar la energia (ya usaste una este turno).");}}


    /**
     * EvolucionarPOkemon. Muestra exclusivamente las cartas que corresponden a la evolucion de un pokemon
     * y luego de elegir, se  muestran pokemon basicos. La evolucion es posible si se cumple el minimo de 1 turno, y los
     * pokemons son compatibles (pre-evolucion y evolucion)
     */
    public void evolucionarPokemon() {
        if (juegoActual == null) {System.out.println("No hay un juego iniciado"); return;}

        List<Carta_FernandaMolina_21668044> mano = juegoActual.getJugadorActual().getMano();
        List<CartaPokemon_FernandaMolina_21668044> evoluciones = new ArrayList<>();
        System.out.println("--- Cartas evolucion en mano " + juegoActual.getJugadorActual().getNombre() + " ---");
        for (Carta_FernandaMolina_21668044 carta : mano) {
            if (carta instanceof CartaPokemon_FernandaMolina_21668044) {
                CartaPokemon_FernandaMolina_21668044 pokemon = (CartaPokemon_FernandaMolina_21668044) carta;

                if (!pokemon.esBasico()) {
                    evoluciones.add(pokemon);
                    System.out.println(pokemon.getId() + " - " + pokemon + " (evoluciona de " + pokemon.getEvolucionaDe() + ")");
                }}}

        if (evoluciones.isEmpty()) { System.out.println("No tienes cartas de evolucion en tu mano."); return;}

        int idEvolucion = lector.leerEntero("ID de la evolucion a jugar: ");
        CartaPokemon_FernandaMolina_21668044 cartaEvolucion = null;
        for (CartaPokemon_FernandaMolina_21668044 e : evoluciones) {
            if (e.getId() == idEvolucion) {cartaEvolucion = e; break;}}

        if (cartaEvolucion == null) {System.out.println("Esa carta no es una evolucion (o no esta en tu mano)."); return;}

        CartaEnJuego_FernandaMolina_21668044 activo = juegoActual.getJugadorActual().getActivo();
        List<CartaEnJuego_FernandaMolina_21668044> banca = juegoActual.getJugadorActual().getBanca();

        System.out.println("--- Pokemon en juego ---");
        if (activo != null) { System.out.println(activo.getId() + " - " + activo.getCarta().getNombre() + " (activo)");}
        for (CartaEnJuego_FernandaMolina_21668044 pokemon : banca) { System.out.println(pokemon.getId() + " - " + pokemon.getCarta().getNombre() + " (banca)");}
        if (activo == null && banca.isEmpty()) { System.out.println("No tienes pokemon en juego."); return;}

        int idPokemon = lector.leerEntero("ID del pokemon a evolucionar: ");
        CartaEnJuego_FernandaMolina_21668044 destino = null;
        if (activo != null && activo.getId() == idPokemon) {destino = activo;}
        else {
            for (CartaEnJuego_FernandaMolina_21668044 pokemon : banca) {
                if (pokemon.getId() == idPokemon) {destino = pokemon; break;}}}

        if (destino == null) { System.out.println("No existe ese pokemon en juego."); return;}

        boolean sipp = juegoActual.evolucionar(cartaEvolucion, destino);
        if (sipp) {
        System.out.println("¡" + destino.getCarta().getNombre() + " evoluciono exitosamente!");
        mostrarJuego();
        } else {
            System.out.println("No se pudo evolucionar (verifica las cartas y que lleve al menos un turno en juego).");
        }
    }

    /**
     * valida que solo se utilice 1 carta de partidario por turno e imprime mensaje si es posible o no usarla
     * Busca la carta en el mazo del jugador, le pide elegir el pokemon destino al que ira el efecto si aplica,
     * le imprime si se utilizo correctamente.
     */
    public void usarCartaEntrenador() {
        if (juegoActual == null) {System.out.println("No hay un juego iniciado"); return;}

        List<Carta_FernandaMolina_21668044> mano = juegoActual.getJugadorActual().getMano();
        List<CartaEntrenador_FernandaMolina_21668044> entrenadores = new ArrayList<>();
        System.out.println("--- Cartas de entrenador en mano del " + juegoActual.getJugadorActual().getNombre() + " ---");

        for (Carta_FernandaMolina_21668044 carta : mano) {
            if (carta instanceof CartaEntrenador_FernandaMolina_21668044) {
                CartaEntrenador_FernandaMolina_21668044 entrenador = (CartaEntrenador_FernandaMolina_21668044) carta;
                entrenadores.add(entrenador);
                System.out.println(entrenador.getId() + " - " + entrenador + " (" + entrenador.getTipo() + ")");
            }}
        if (entrenadores.isEmpty()) {
            System.out.println("No tienes cartas de entrenador en tu mano"); return;
        }

        int id = lector.leerEntero("Id de la carta de entrenador a usar: ");
        CartaEntrenador_FernandaMolina_21668044 elegida = null;
        for (CartaEntrenador_FernandaMolina_21668044 e : entrenadores) {
            if (e.getId() == id) { elegida = e; break; }
        }
        if (elegida == null) {
            System.out.println("Esa carta no es un entrenador (o no esta en tu mano)"); return;
        }

        //Efecto que necesite pokemon
        CartaEnJuego_FernandaMolina_21668044 activo = juegoActual.getJugadorActual().getActivo();
        List<CartaEnJuego_FernandaMolina_21668044> banca = juegoActual.getJugadorActual().getBanca();
        System.out.println("--- Pokemon en juego ---");
        if (activo != null) {
            System.out.println(activo.getId() + " - " + activo.getCarta().getNombre() + " (activo)");
        }
        for (CartaEnJuego_FernandaMolina_21668044 pokemon : banca) { System.out.println(pokemon.getId() + " - " + pokemon.getCarta().getNombre() + " (banca)");
        }
        int idObjetivo = lector.leerEntero("Id de pokemon objetivo (-1 si la carta no necesita pokemon): ");
        List<Object> argsExtras = new ArrayList<>();
        if (idObjetivo != -1) {
            CartaEnJuego_FernandaMolina_21668044 objetivo = null;

            if (activo != null && activo.getId() == idObjetivo) {
                objetivo = activo;
            } else {
                for (CartaEnJuego_FernandaMolina_21668044 pokemon : banca) {
                    if (pokemon.getId() == idObjetivo) {
                        objetivo = pokemon;
                        break; }}}
            if (objetivo != null) { argsExtras.add(objetivo);
            }
        }

        boolean sipp = juegoActual.usarCartaEntrenador(elegida, argsExtras);

        if (sipp) {System.out.println("Usaste " + elegida.getNombre() + ".");
            mostrarJuego();
        } else {
            System.out.println("No se pudo usar esa carta (ya jugaste un partidario este turno).");}}

    /**
     *  Metodo el cual lee la habilidad que el jugador quiere usar respecto a su pokemon elegido.
     *  en caso de ser valido o invalido imprime ciertos mensajes en la consola para actualizar
     *  al jugador acerca de su jugada
     */
    /**public void usarHabilidadPokemon() {
     * if (juegoActual == null) {System.out.println("No hay un juego iniciado"); return;}
     *
     *         CartaEnJuego_FernandaMolina_21668044 activo = juegoActual.getJugadorActual().getActivo();
     *         List<CartaEnJuego_FernandaMolina_21668044> banca = juegoActual.getJugadorActual().getBanca();
     *
     *         System.out.println("--- Pokemon con habilidad del " + juegoActual.getJugadorActual().getNombre() + " ---");
     *         List<CartaEnJuego_FernandaMolina_21668044> disponibles = new ArrayList<>();
     *         if (activo != null && activo.getCarta().getHabilidad() != null) {
     *             disponibles.add(activo);
     *             System.out.println();}
     *
     */


}
