import java.util.ArrayList;
import java.util.List;

public class MenuPartida_FernandaMolina_21668044 {

    private final Listados_FernandaMolina_21668044 listados;
    private final EntradaPlayer_FernandaMolina_21668044 lector;
    private Juego_FernandaMolina_21668044 juegoActual;

    public MenuPartida_FernandaMolina_21668044(Listados_FernandaMolina_21668044 listados, EntradaPlayer_FernandaMolina_21668044 lector) {
        this.listados = listados;
        this.lector = lector;
        this.juegoActual = null;
    }

    public boolean juegoIniciado() {
        return juegoActual != null;
    }

    public void iniciarJuego() {
        listados.listarMazos();
        int idMazo1 = lector.leerEntero("id mazo del jugador 1: ");
        int idMazo2 = lector.leerEntero("id mazo del jugador 2: ");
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

    //crear2mazos ya arma los 2 mazos, los agrega al catalogo, e inicia el juego: solo se recibe el resultado.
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

    public void jugarABanca() {
        if (juegoActual == null) {
            System.out.println("No hay un juego iniciado"); return;}

        List<Carta_FernandaMolina_21668044> mano = juegoActual.getJugadorActual().getMano();
        System.out.println("--- mano de " + juegoActual.getJugadorActual().getNombre() + " ---");
        for (Carta_FernandaMolina_21668044 carta : mano) {
            System.out.println(carta.getId() + " - " + carta);
        }

        int id = lector.leerEntero("id del pokemon basico a jugar a banca: ");
        Carta_FernandaMolina_21668044 carta = null;
        for (Carta_FernandaMolina_21668044 c : mano) {
            if (c.getId() == id) {
                carta = c;
                break; }}
        if (!(carta instanceof CartaPokemon_FernandaMolina_21668044)) {
            System.out.println("Esa carta no es un pokemon (o no esta en tu mano!))"); return;}

        CartaPokemon_FernandaMolina_21668044 cartaPokemon = (CartaPokemon_FernandaMolina_21668044) carta;
        boolean sipp = juegoActual.jugarABanca(cartaPokemon);
        if (sipp) {
            System.out.println(cartaPokemon.getNombre() + " se agrego a la banca.");
            mostrarJuego();
        } else {
            System.out.println("ERROR, eso no va en las reglas");}}


    public void cambiarPokemonActivo() {
        if (juegoActual == null) {
            System.out.println("No hay un juego iniciado");
            return;}

        List<CartaEnJuego_FernandaMolina_21668044> banca = juegoActual.getJugadorActual().getBanca();
        if (banca.isEmpty()) {
            System.out.println("No tienes pokemon en la banca.");
            return;}

        System.out.println("--- banca del " + juegoActual.getJugadorActual().getNombre() + " ---");
        for (CartaEnJuego_FernandaMolina_21668044 pokemon : banca) {
            System.out.println(pokemon.getId() + " - " + pokemon.getCarta().getNombre());
        }
        int id = lector.leerEntero("id del pokemon que pasa a activo: ");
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

    public void pasarTurno() {
        if (juegoActual == null) {System.out.println("No hay un juego iniciado");
            return;}

        juegoActual.pasarTurno();
        System.out.println("Turno pasado. Ahora es el turno del " + juegoActual.getJugadorActual().getNombre() + ".");
        mostrarJuego();
    }

    public void robaCarta(){
        if (juegoActual == null) { //caso de error
            System.out.println("No hay un juego iniciado");return;}

        Carta_FernandaMolina_21668044 carta = juegoActual.robaCarta();
        if (juegoActual.Terminado()) { System.out.println(juegoActual.getMensajeFinal()); mostrarJuego(); return;}

        if (carta == null) {System.out.println("Ya hiciste una accion en este turno, no puedes robar."); return;}

        System.out.println("Robaste un/a: " + carta.getNombre()); mostrarJuego();}


    public void usarCartaEnergia() {
        if (juegoActual == null) {System.out.println("No hay un juego iniciado"); return;}

        if (juegoActual.EnergiaUsadaEsteTurno()) { System.out.println("Ya usaste una energia este turno."); return;}

        List<Carta_FernandaMolina_21668044> mano = juegoActual.getJugadorActual().getMano();
        List<CartaEnergia_FernandaMolina_21668044> energias = new ArrayList<>();

        System.out.println("--- energias en mano " + juegoActual.getJugadorActual().getNombre() + " ---");
        for (Carta_FernandaMolina_21668044 carta : mano) {
            if (carta instanceof CartaEnergia_FernandaMolina_21668044) {
                energias.add((CartaEnergia_FernandaMolina_21668044) carta);
                System.out.println(carta.getId() + " - " + carta); } }

        if (energias.isEmpty()) {System.out.println("No tienes cartas de energia en tu mano."); return;}

        int idEnergia = lector.leerEntero("id de la energia a usar: ");
        CartaEnergia_FernandaMolina_21668044 energia = null;

        for (CartaEnergia_FernandaMolina_21668044 e : energias) {
            if (e.getId() == idEnergia) { energia = e; break; }}

        if (energia == null) {System.out.println("Esa carta no es una energia (o no esta en tu mano)."); return;}

        CartaEnJuego_FernandaMolina_21668044 activo = juegoActual.getJugadorActual().getActivo();
        List<CartaEnJuego_FernandaMolina_21668044> banca = juegoActual.getJugadorActual().getBanca();

        System.out.println("--- pokemons en mano ---");
        if (activo != null) {System.out.println(activo.getId() + " - " + activo.getCarta().getNombre() + " (activo)"); }

        for (CartaEnJuego_FernandaMolina_21668044 pokemon : banca) { System.out.println(pokemon.getId() + " - " + pokemon.getCarta().getNombre() + " (banca)"); }

        if (activo == null && banca.isEmpty()) { System.out.println("No tienes pokemon en juego."); return;}

        int idPokemon = lector.leerEntero("id del pokemon al que le agregas la energia: ");
        CartaEnJuego_FernandaMolina_21668044 destino = null;
        if (activo != null && activo.getId() == idPokemon) { destino = activo;}

        else {
            for (CartaEnJuego_FernandaMolina_21668044 pokemon : banca) {
                if (pokemon.getId() == idPokemon) {destino = pokemon; break;}}}

        if (destino == null) { System.out.println("No existe ese pokemon en juego."); return;}

        boolean sipp = juegoActual.usarCartaEnergia(energia, destino);
        if (sipp) {System.out.println(energia.getNombre() + " se agrego a " + destino.getCarta().getNombre() + "."); mostrarJuego();

        } else {System.out.println("No se pudo usar la energia (ya usaste una este turno).");}}


    public void evolucionarPokemon() {
        if (juegoActual == null) {System.out.println("No hay un juego iniciado"); return;}

        List<Carta_FernandaMolina_21668044> mano = juegoActual.getJugadorActual().getMano();
        List<CartaPokemon_FernandaMolina_21668044> evoluciones = new ArrayList<>();
        System.out.println("--- cartas evolucion en mano " + juegoActual.getJugadorActual().getNombre() + " ---");
        for (Carta_FernandaMolina_21668044 carta : mano) {
            if (carta instanceof CartaPokemon_FernandaMolina_21668044) {
                CartaPokemon_FernandaMolina_21668044 pokemon = (CartaPokemon_FernandaMolina_21668044) carta;

                if (!pokemon.esBasico()) {
                    evoluciones.add(pokemon);
                    System.out.println(pokemon.getId() + " - " + pokemon + " (evoluciona de " + pokemon.getEvolucionaDe() + ")");
                }}}

        if (evoluciones.isEmpty()) { System.out.println("No tienes cartas de evolucion en tu mano."); return;}

        int idEvolucion = lector.leerEntero("id de la evolucion a jugar: ");
        CartaPokemon_FernandaMolina_21668044 cartaEvolucion = null;
        for (CartaPokemon_FernandaMolina_21668044 e : evoluciones) {
            if (e.getId() == idEvolucion) {cartaEvolucion = e; break;}}

        if (cartaEvolucion == null) {System.out.println("Esa carta no es una evolucion (o no esta en tu mano)."); return;}

        CartaEnJuego_FernandaMolina_21668044 activo = juegoActual.getJugadorActual().getActivo();
        List<CartaEnJuego_FernandaMolina_21668044> banca = juegoActual.getJugadorActual().getBanca();

        System.out.println("--- pokemon en juego ---");
        if (activo != null) { System.out.println(activo.getId() + " - " + activo.getCarta().getNombre() + " (activo)");}
        for (CartaEnJuego_FernandaMolina_21668044 pokemon : banca) { System.out.println(pokemon.getId() + " - " + pokemon.getCarta().getNombre() + " (banca)");}
        if (activo == null && banca.isEmpty()) { System.out.println("No tienes pokemon en juego."); return;}

        int idPokemon = lector.leerEntero("id del pokemon a evolucionar: ");
        CartaEnJuego_FernandaMolina_21668044 destino = null;
        if (activo != null && activo.getId() == idPokemon) {destino = activo;}
        else {
            for (CartaEnJuego_FernandaMolina_21668044 pokemon : banca) {
                if (pokemon.getId() == idPokemon) {destino = pokemon; break;}}}

        if (destino == null) { System.out.println("No existe ese pokemon en juego."); return;}

        boolean sipp = juegoActual.evolucionar(cartaEvolucion, destino);
        if (sipp) {
        System.out.println(destino.getCarta().getNombre() + " evoluciono exitosamente!");
        mostrarJuego();
        } else {
            System.out.println("No se pudo evolucionar (verifica que la carta evolucione de ese pokemon y que lleve al menos un turno en juego).");
        }
    }
}