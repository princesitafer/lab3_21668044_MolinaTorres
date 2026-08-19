import java.util.List;

/**
 * Efecto de carta de entrenador tipo objeto la cual funciona similar a cambio {@link EfectoCambio_FernandaMolina_21668044}
 * Busca un pokemon random y lo atrae al jugador. Sin embargo el pokemon seleccionado de manera
 * aleatoria sale del mazo e ingresa a la mano del jugador (Funciona como sacar una carta de la baraja,
 * pero asegurando que sea un pokemon)
 */
public class EfectoPokeball_FernandaMolina_21668044 implements Efecto_FernandaMolina_21668044 {

    @Override
    public Juego_FernandaMolina_21668044 ejecutar(Juego_FernandaMolina_21668044 juegoIn, List<Object> argsExtras) {
        Jugador_FernandaMolina_21668044 jugador = juegoIn.getJugadorActual();
        CartaPokemon_FernandaMolina_21668044 encontrado = jugador.getMazo().buscarPokemonRandom();

        if (encontrado != null) { jugador.agregarAMano(encontrado);
        }
        return juegoIn;}}
