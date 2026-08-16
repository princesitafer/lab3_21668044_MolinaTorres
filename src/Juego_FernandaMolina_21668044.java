import java.util.List;
import java.util.Random;
import java.util.Map;
import java.util.HashMap;

public class Juego_FernandaMolina_21668044 {

    //atributoos
    private final Jugador_FernandaMolina_21668044 jugador1;
    private final Jugador_FernandaMolina_21668044 jugador2;
    private Jugador_FernandaMolina_21668044 jugadorActual;
    private boolean energiaUsadaEsteTurno;
    private boolean partidarioUsadoEsteTurno;
    private boolean cartaRobadaEsteTurno;
    private boolean terminado;
    private String mensajeFinal;

    //constructor
    Juego_FernandaMolina_21668044(Jugador_FernandaMolina_21668044 jugador1, Jugador_FernandaMolina_21668044 jugador2, Jugador_FernandaMolina_21668044 jugadorInicial) {
        this.jugador1 = jugador1;
        this.jugador2 = jugador2;
        this.jugadorActual = jugadorInicial;
        this.energiaUsadaEsteTurno = false;
        this.partidarioUsadoEsteTurno = false;
        this.cartaRobadaEsteTurno = false;
        this.terminado = false;
        this.mensajeFinal = null;}

    // getters
    public Jugador_FernandaMolina_21668044 getJugador1() {return jugador1;}
    public Jugador_FernandaMolina_21668044 getJugador2() {return jugador2;}
    public Jugador_FernandaMolina_21668044 getJugadorActual() {return jugadorActual;}
    public Jugador_FernandaMolina_21668044 getRival() {return jugadorActual == jugador1 ? jugador2 : jugador1;}
    public boolean EnergiaUsadaEsteTurno() {return energiaUsadaEsteTurno;}
    public boolean PartidarioUsadoEsteTurno() {return partidarioUsadoEsteTurno;}
    public boolean CartaRobadaEsteTurno() {return cartaRobadaEsteTurno;}
    public boolean Terminado() {return terminado;}
    public String getMensajeFinal() {return mensajeFinal;}

    //setters
    public void marcarEnergiaUsada() {energiaUsadaEsteTurno = true;}
    public void marcarPartidarioUsado() {partidarioUsadoEsteTurno = true;}
    public void marcarCartaRobada() {cartaRobadaEsteTurno = true;}

    public void pasarTurno() {
        jugadorActual = getRival();
        energiaUsadaEsteTurno = false;
        partidarioUsadoEsteTurno = false;
        cartaRobadaEsteTurno = false;}

    //caso de cumplir las flags
    public void terminarJuego(String mensaje) {
        terminado = true;
        mensajeFinal = mensaje;}

    public static Juego_FernandaMolina_21668044 iniciar(Mazo_FernandaMolina_21668044 mazo1, Mazo_FernandaMolina_21668044 mazo2) {
        Jugador_FernandaMolina_21668044 jugador1 = prepararJugador("Jugador 1", mazo1);
        Jugador_FernandaMolina_21668044 jugador2 = prepararJugador("Jugador 2", mazo2);

        Random random = new Random();Jugador_FernandaMolina_21668044 jugadorInicial = random.nextBoolean() ? jugador1 : jugador2;
        return new Juego_FernandaMolina_21668044(jugador1, jugador2, jugadorInicial);}

    private static Jugador_FernandaMolina_21668044 prepararJugador(String nombre, Mazo_FernandaMolina_21668044 mazo) {
        List<Carta_FernandaMolina_21668044> mano;
        do {
            mazo.barajar();
            mano = mazo.robar(7);
        if (!tienePokemonBasico(mano)) {
            mazo.devolverCartas(mano); }}

        while (!tienePokemonBasico(mano)) ;
        List<Carta_FernandaMolina_21668044> premios = mazo.robar(6);
        return new Jugador_FernandaMolina_21668044(nombre, mano, mazo, premios);
    }
    private static boolean tienePokemonBasico(List<Carta_FernandaMolina_21668044> cartas) {
        for (Carta_FernandaMolina_21668044 carta : cartas) {
            if (carta instanceof CartaPokemon_FernandaMolina_21668044) {
                CartaPokemon_FernandaMolina_21668044 pokemon = (CartaPokemon_FernandaMolina_21668044) carta;
                if (pokemon.esBasico()) {return true; }}}
        return false; }

    public String mostrarJuego() {
        StringBuilder sb = new StringBuilder();
        sb.append("------------------------\n");
        sb.append("¡¡¡ES TURNO DE ").append(jugadorActual.getNombre()).append("!!!!\n\n");
        sb.append(formatearJugador(jugador1, jugador1 == jugadorActual));
        sb.append(formatearJugador(jugador2, jugador2 == jugadorActual));
        sb.append("------------------------");
        return sb.toString();
    }

    private static String formatearJugador(Jugador_FernandaMolina_21668044 jugador, boolean esTurnoActual) {
        StringBuilder sb = new StringBuilder();
        sb.append("--- ").append(jugador.getNombre()).append(" ---\n");

        sb.append("activo: ").append(formatearPokemonEnJuego(jugador.getActivo())).append("\n");

        sb.append("banca:");
        if (jugador.getBanca().isEmpty()) {
            sb.append(" vacia");
        } else {
            for (CartaEnJuego_FernandaMolina_21668044 pokemon : jugador.getBanca()) {
                sb.append("\n  - ").append(formatearPokemonEnJuego(pokemon));}}
        sb.append("\n");

        sb.append("mano: ");
        if (esTurnoActual) {
            List<Carta_FernandaMolina_21668044> mano = jugador.getMano();
            if (mano.isEmpty()) {
                sb.append("vacia");
            } else {
                for (int i = 0; i < mano.size(); i++) {
                    if (i > 0) {
                        sb.append(", ");} sb.append(mano.get(i).getNombre());}}

        } else {
            sb.append(jugador.getMano().size()).append(" cartas");
        }
        sb.append("\n");

        sb.append("premios: ").append(jugador.getPremios().size()).append("\n");
        sb.append("mazo: ").append(jugador.getMazo().tamano()).append(" cartas\n");

        sb.append("descarte:");
        if (jugador.getDescarte().isEmpty()) {
            sb.append(" vacio");
        } else {
            for (Carta_FernandaMolina_21668044 carta : jugador.getDescarte()) {
                sb.append(" ").append(carta.getNombre());}}

        sb.append("\n\n");
        return sb.toString();
    }

    private static String formatearPokemonEnJuego(CartaEnJuego_FernandaMolina_21668044 pokemon) {
        if (pokemon == null) {
            return "ninguno";}

        CartaPokemon_FernandaMolina_21668044 carta = pokemon.getCarta();
        String etapa = carta.esBasico() ? "basico" : "evolucion";
        String debilidad = carta.getDebilidad() == null ? "ninguna" : carta.getDebilidad();
        String resistencia = carta.getResistencia() == null ? "ninguna" : carta.getResistencia();

        Map<String, Integer> conteoEnergias = new HashMap<>();
        for (CartaEnergia_FernandaMolina_21668044 energia : pokemon.getEnergias()) {
            conteoEnergias.merge(energia.getNombre(), 1, Integer::sum);
        }
        StringBuilder energiasStr = new StringBuilder();
        for (Map.Entry<String, Integer> entrada : conteoEnergias.entrySet()) {
            if (energiasStr.length() > 0) {
                energiasStr.append(", ");
            }
            energiasStr.append(entrada.getKey()).append(" x").append(entrada.getValue());
        }
        if (energiasStr.length() == 0) {
            energiasStr.append("ninguna");
        }

        return carta.getNombre() + " [" + carta.getTipo() + " | " + etapa + "] - PS: "
                + pokemon.getPsActual() + "/" + carta.getPs()
                + " | debilidad: " + debilidad
                + " | debilidad: " + debilidad
                + " | resistencia: " + resistencia
                + " | energias: " + energiasStr
                + " | dano: " + pokemon.getDanoAcumulado()
                + " | estado: " + pokemon.getEstado();}

    public boolean jugarABanca(CartaPokemon_FernandaMolina_21668044 carta) {
        if (carta == null || !carta.esBasico()) {return false;}

        if (!jugadorActual.getMano().contains(carta)) {return false;}

        CartaEnJuego_FernandaMolina_21668044 nuevoEnJuego = new CartaEnJuego_FernandaMolina_21668044(carta);
        boolean agregado = jugadorActual.agregarABanca(nuevoEnJuego);
        if (!agregado) {return false;}

        jugadorActual.quitarDeMano(carta);
        return true;}


    //activar pokemon
    public boolean cambiarPokemonActivo(CartaEnJuego_FernandaMolina_21668044 pokemonBanca) {
        if (pokemonBanca == null || !jugadorActual.getBanca().contains(pokemonBanca)) {return false;}

        CartaEnJuego_FernandaMolina_21668044 activoActual = jugadorActual.getActivo();
        if (activoActual != null) {
            int costoRetirada = activoActual.getCarta().getCostoRetirada();
            if (activoActual.getEnergias().size() < costoRetirada) {return false;}

            List<CartaEnergia_FernandaMolina_21668044> descartadas = activoActual.descartarEnergias(costoRetirada);
            for (CartaEnergia_FernandaMolina_21668044 energia : descartadas) {
                jugadorActual.agregarADescarte(energia);}}

        jugadorActual.quitarDeBanca(pokemonBanca);
        if (activoActual != null) {jugadorActual.agregarABanca(activoActual);}

        jugadorActual.setActivo(pokemonBanca);
        return true;
    }
}
