import java.util.List;
import java.util.ArrayList;

/**
 * Representa a un jugador dentro de la partida. Controlando las zonas del jugador:
 * mazo, pokemon activo, banca, mano, cartas premio, descarte.
 */
public class Jugador_FernandaMolina_21668044 {
    private static final int MAX_BANCA = 5;
    private final String nombre;
    private CartaEnJuego_FernandaMolina_21668044 activo;
    private final List<CartaEnJuego_FernandaMolina_21668044> banca;
    private final List<Carta_FernandaMolina_21668044> mano;
    private final Mazo_FernandaMolina_21668044 mazo;
    private final List<Carta_FernandaMolina_21668044> premios;
    private final List<Carta_FernandaMolina_21668044> descarte;

    /**
     * Constructor, crea un nuevo jugador y prepara sus zonas. De esta manera, la banca y pila
     * de descarte comienzan vacias. Y el pokemon activo debe ser nulo hasta que el mismo
     * decida cuando poner uno
     * @param nombre noombre del jugador (jugador1)
     * @param mano lista de cartas que se saca de la baraja del jugador
     * @param mazo mazo validado y barajado del propio jugador
     * @param premios cartas separadas al inicio que funcionan como condicion de victoria
     */
    public Jugador_FernandaMolina_21668044(String nombre, List<Carta_FernandaMolina_21668044> mano,  Mazo_FernandaMolina_21668044 mazo, List<Carta_FernandaMolina_21668044> premios) {
        this.nombre = nombre;
        this.activo = null;
        this.banca = new ArrayList<>();
        this.mano = new ArrayList<>(mano);
        this.mazo = mazo;
        this.premios = new ArrayList<>(premios);
        this.descarte = new ArrayList<>();
    }
    //getters
    public String getNombre() { return nombre; }

    public CartaEnJuego_FernandaMolina_21668044 getActivo() { return activo; }

    public List<CartaEnJuego_FernandaMolina_21668044> getBanca() { return banca; }

    public List<Carta_FernandaMolina_21668044> getMano() { return mano; }

    public Mazo_FernandaMolina_21668044 getMazo() { return mazo; }

    public List<Carta_FernandaMolina_21668044> getPremios() { return premios; }

    public List<Carta_FernandaMolina_21668044> getDescarte() { return descarte;}

    //setters
    public void setActivo(CartaEnJuego_FernandaMolina_21668044 nuevoActivo) { activo = nuevoActivo; }

    /**
     * Coloca un nuevo pokemon a la banca del jugador, debe validarse la accion
     * en donde no se excesa el limite de la banca (5 jugadores)
     * @param pokemon pokemon que se quiere colocar
     * @return true si se agrega a la banca, en caso contrario es falso
     */
    public boolean agregarABanca(CartaEnJuego_FernandaMolina_21668044 pokemon) {
        if (banca.size() >= MAX_BANCA) {
            return false; } // si no es posible, retorna falso

        banca.add(pokemon);return true;}

    public void quitarDeBanca(CartaEnJuego_FernandaMolina_21668044 pokemon) { banca.remove(pokemon); }

    public void agregarAMano(Carta_FernandaMolina_21668044 carta) { mano.add(carta); }

    public void agregarAMano(List<Carta_FernandaMolina_21668044> cartas) { mano.addAll(cartas); }

    public void quitarDeMano(Carta_FernandaMolina_21668044 carta) { mano.remove(carta);}

    //toma n cantidad de premios (depende de si es ex o no)

    /**
     * Metodo el cual toma una n cantida de cartas de premio las cuales se dirigen a la mano del jugador
     * Esto sirve al derribar un pokemon, ya que luego de esto se deben retirar premios:
     * 1 premio si el pokemon derribado es normal
     * 2 premios si el pokemon derribado es EX
     * @param cantidad numero de cartas premios a retirar
     */
    public void tomarPremios(int cantidad) {
        int n = Math.min(cantidad, premios.size());
        List<Carta_FernandaMolina_21668044> tomadas = new ArrayList<>(premios.subList(0, n));
        premios.subList(0, n).clear();
        mano.addAll(tomadas); }

    public void agregarADescarte(Carta_FernandaMolina_21668044 carta) {descarte.add(carta); }
    public void agregarADescarte(List<Carta_FernandaMolina_21668044> cartas) {descarte.addAll(cartas);}
}

