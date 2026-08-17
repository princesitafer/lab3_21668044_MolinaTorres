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
            System.out.println("no hay un mazo con ese id");
            return;
        }

        juegoActual = Juego_FernandaMolina_21668044.iniciar(mazo1, mazo2);
        System.out.println("juego iniciado, comienza el" + juegoActual.getJugadorActual().getNombre() + ".");
        mostrarJuego();
    }

    //crear2mazos ya arma los 2 mazos, los agrega al catalogo, e inicia el juego: solo se recibe el resultado.
    public void iniciarJuegoPrueba() {
        juegoActual = MazoPrueba_FernandaMolina_21668044.crear2mazos(listados);
        System.out.println("juego de prueba iniciado. comienza el " + juegoActual.getJugadorActual().getNombre() + ".");
        mostrarJuego();
    }

    public void mostrarJuego() {
        if (juegoActual == null) {
            System.out.println("no hay un juego iniciado");
            return;
        }
        System.out.println(juegoActual.mostrarJuego());
    }

    public void jugarABanca() {
        if (juegoActual == null) {
            System.out.println("no hay un juego iniciado"); return;}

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
            System.out.println("esa carta no es un pokemon (o no esta en tu mano!))"); return;}

        CartaPokemon_FernandaMolina_21668044 cartaPokemon = (CartaPokemon_FernandaMolina_21668044) carta;
        boolean sipp = juegoActual.jugarABanca(cartaPokemon);
        if (sipp) {
            System.out.println(cartaPokemon.getNombre() + " se agrego a la banca.");
            pasarTurno();
        } else {
            System.out.println("error, eso no va en las reglas");}}


    public void cambiarPokemonActivo() {
        if (juegoActual == null) {
            System.out.println("no hay un juego iniciado");
            return;}

        List<CartaEnJuego_FernandaMolina_21668044> banca = juegoActual.getJugadorActual().getBanca();
        if (banca.isEmpty()) {
            System.out.println("no tienes pokemon en la banca.");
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
            System.out.println("no existe ese pokemon en tu banca."); return;}

        boolean sipp = juegoActual.cambiarPokemonActivo(elegido);
        if (sipp) {
            System.out.println(elegido.getCarta().getNombre() + " ahora es el activo.");
            pasarTurno();} else {
            System.out.println("no se pudo cambiar (energia insuficiente para la retirada).");}
    }

    public void pasarTurno() {
        if (juegoActual == null) {System.out.println("no hay un juego iniciado");
            return;}

        juegoActual.pasarTurno();
        System.out.println("turno pasado.ahora es el turno del " + juegoActual.getJugadorActual().getNombre() + ".");
        mostrarJuego();
    }
}