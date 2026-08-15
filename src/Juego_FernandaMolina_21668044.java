import java.util.List;
import java.util.Random;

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
        return false; }}
