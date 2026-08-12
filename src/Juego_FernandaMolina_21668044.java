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
}