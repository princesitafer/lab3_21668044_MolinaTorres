import java.util.List;
import java.util.ArrayList;

public class Jugador_FernandaMolina_21668044 {
    private static final int MAX_BANCA = 5;
    private final String nombre;
    private CartaEnJuego_FernandaMolina_21668044 activo;
    private final List<CartaEnJuego_FernandaMolina_21668044> banca;
    private final List<Carta_FernandaMolina_21668044> mano;
    private final Mazo_FernandaMolina_21668044 mazo;
    private final List<Carta_FernandaMolina_21668044> premios;
    private final List<Carta_FernandaMolina_21668044> descarte;

    //constructor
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

    public boolean agregarABanca(CartaEnJuego_FernandaMolina_21668044 pokemon) {
        if (banca.size() >= MAX_BANCA) {
            return false; } // si no es posible, retorna falso

        banca.add(pokemon);return true;}

    public void quitarDeBanca(CartaEnJuego_FernandaMolina_21668044 pokemon) { banca.remove(pokemon); }

    public void agregarAMano(Carta_FernandaMolina_21668044 carta) { mano.add(carta); }

    public void agregarAMano(List<Carta_FernandaMolina_21668044> cartas) { mano.addAll(cartas); }

    public void quitarDeMano(Carta_FernandaMolina_21668044 carta) { mano.remove(carta);}

    //toma n cantidad de premios (depende de si es ex o no)
    public void tomarPremios(int cantidad) {
        int n = Math.min(cantidad, premios.size());
        List<Carta_FernandaMolina_21668044> tomadas = new ArrayList<>(premios.subList(0, n));
        premios.subList(0, n).clear();
        mano.addAll(tomadas); }

    public void agregarADescarte(Carta_FernandaMolina_21668044 carta) {descarte.add(carta); }
    public void agregarADescarte(List<Carta_FernandaMolina_21668044> cartas) {descarte.addAll(cartas);}
}

