import java.util.ArrayList;
import java.util.List;

/**
 *  * Efecto original de pokemon de partidario profesor OaK.
 *  * Descarta la mano del jugador que juega esta carta y roba 7 cartas nuevas.
 *  * (rehace su mano)
 */
public class EfectoProfeOak_FernandaMolina_21668044 implements Efecto_FernandaMolina_21668044 {

    @Override
    public Juego_FernandaMolina_21668044 ejecutar(Juego_FernandaMolina_21668044 juegoIn, List<Object> argsExtras) {
        Jugador_FernandaMolina_21668044 jugador = juegoIn.getJugadorActual();

        List<Carta_FernandaMolina_21668044> manoActual = new ArrayList<>(jugador.getMano());
        for (Carta_FernandaMolina_21668044 carta : manoActual) {
            jugador.quitarDeMano(carta);}

        jugador.agregarADescarte(manoActual);

        List<Carta_FernandaMolina_21668044> nuevas = jugador.getMazo().robar(7);
        jugador.agregarAMano(nuevas);

        return juegoIn;}}