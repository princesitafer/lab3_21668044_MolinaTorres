import java.util.List;
import java.util.Random;

/**
 * cambia el pokemon activo del del jugador quien juega esta carta por uno random que esta en su banca
 * sin necesidad de pagar el costo de retirada
 * No necesita argsExtras ya que no requiere condiciones (pokemonDestino, cantidad, entre otras)
 */
public class EfectoCambio_FernandaMolina_21668044 implements Efecto_FernandaMolina_21668044 {
    private final Random random = new Random();

    /**
     * Ejecuta el efecto de cambio en el turno, de manera random se escoge
     * un pokemon de la banca y lo cambia por el pokemon activo actual
     * En caso de que el jugador no tenga pokemon basicos o disponibleds en la banca,
     * no genera cambios en el juego pero se descarta la carta de todas maneras
     * @param juegoIn juego actual
     * @param argsExtras no se utiliza en este efecto
     * @return juego actualizado, luego de aplicar la carta
     */
    @Override
    public Juego_FernandaMolina_21668044 ejecutar(Juego_FernandaMolina_21668044 juegoIn, List<Object> argsExtras) {
        Jugador_FernandaMolina_21668044 jugador = juegoIn.getJugadorActual();
        List<CartaEnJuego_FernandaMolina_21668044> banca = jugador.getBanca();

        if (banca.isEmpty()) { return juegoIn;}

        int indice = random.nextInt(banca.size());
        CartaEnJuego_FernandaMolina_21668044 nuevoActivo = banca.get(indice);
        CartaEnJuego_FernandaMolina_21668044 activoActual = jugador.getActivo();

        jugador.quitarDeBanca(nuevoActivo);
        if (activoActual != null) { jugador.agregarABanca(activoActual);}

        jugador.setActivo(nuevoActivo);
        return juegoIn;}}