import java.util.List;

/**
 * Cura una cantidad indicada a un pokemon el cual esta en juego (banca o activo)
 * Este efecto se reutiliza para habilidades u objetos que curen, por lo tanto solo cambia
 * la cantidad.
 * El objetivo a curar se va recibie en argsExtras
 */
public class EfectoCura_FernandaMolina_21668044 implements Efecto_FernandaMolina_21668044 {
    private final int cantidad;

    /**
     * Constructor, permite crear el efecto el cual cura a un pokemon
     * @param cantidad cantidad numerica de puntos de dano que curara
     */
    public EfectoCura_FernandaMolina_21668044(int cantidad) {
        this.cantidad = cantidad;}

    /**
     * ejecuta el efecto de curar sobre el pokemon objetivo verificando argsExtras
     * @param juegoIn estado actual del juego
     * @param argsExtras lista de argumentos donde argsExtras.get(0) es el pokemon
     * @return estado del juego modificado (pokemon curado)
     */
    @Override
    public Juego_FernandaMolina_21668044 ejecutar(Juego_FernandaMolina_21668044 juegoIn, List<Object> argsExtras) {
        if (argsExtras.isEmpty()) { return juegoIn;}

        Object primero = argsExtras.get(0);
        if (!(primero instanceof CartaEnJuego_FernandaMolina_21668044)) {return juegoIn;}

        CartaEnJuego_FernandaMolina_21668044 pokemon = (CartaEnJuego_FernandaMolina_21668044) primero;
        pokemon.curar(cantidad);
        return juegoIn;}}