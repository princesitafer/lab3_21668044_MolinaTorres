import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/**
 * Representa un mazo de un jugador {@link Jugador_FernandaMolina_21668044}
 * Guarda las cartas y verifica que sea valido respecto las reglas
 */
public class Mazo_FernandaMolina_21668044 {
    private static int contadorId = 0;
    private final int id;
    private final List<Carta_FernandaMolina_21668044> cartas;

    //constructor privado (para crear un mazo se utiliza crear())
    private Mazo_FernandaMolina_21668044(List<Carta_FernandaMolina_21668044> cartas) {
        this.id = contadorId++;
        this.cartas = cartas;
    }

    /**
     * Crea un mazo a partir de una lista de cartas, sin embargo antes de armarlo, se debe verificar a
     * a traves de {@link #esValido(List)}
     * @param cartas coleccion de cartas que el jugador quiere usar en su mazo
     * @return mazo listo para jugar o null en caso de error
     */
    public static Mazo_FernandaMolina_21668044 crear(List<Carta_FernandaMolina_21668044> cartas) {
        if (!esValido(cartas)) {
            return null; }
        return new Mazo_FernandaMolina_21668044(new ArrayList<>(cartas));
    }

    /**
     * Revisa si la lista de cartas es valida para una partida respecto a la reglas, debe contar con:
     * 60 cartas
     * minimo 1 pokemon basico
     * no tener 4 pokemon ni cartaEntrenador identicos
     * @param cartas lista de cartas a verificar
     * @return true si la baraja es valida, FALSE en caso contrario
     */
    public static boolean esValido(List<Carta_FernandaMolina_21668044> cartas) {
        if (cartas.size() != 60) {
            return false;
        }
        Map<String, Integer> copiasPorNombre = new HashMap<>();
        boolean tieneBasico = false;
        for (Carta_FernandaMolina_21668044 carta : cartas) {
            if (!(carta instanceof CartaEnergia_FernandaMolina_21668044)) {
                copiasPorNombre.merge(carta.getNombre(), 1, Integer::sum);
            }
            if (carta instanceof CartaPokemon_FernandaMolina_21668044) {
                CartaPokemon_FernandaMolina_21668044 cartaPokemon = (CartaPokemon_FernandaMolina_21668044) carta;
                if (cartaPokemon.esBasico()) {
                    tieneBasico = true;
                }
            }
        }
        for (int copias : copiasPorNombre.values()) {
            if (copias > 4) {
                return false;
            }
        }
        return tieneBasico;
    }
    //getters atributos
    public int getId() {return id;}
    public int tamano() { return cartas.size();}
    public boolean estaVacio() { return cartas.isEmpty(); }
    public void barajar() { Collections.shuffle(cartas);}

    /**
     * Saca una cantidad especificada de cartas de la baraja del propio jugador
     * para evitar errores, si se piden mas cartas de las que hay disponibles, se sacan las que quedan
     * @param cantidad numero de cartas a sacar
     * @return lista con las cartas sacadas
     */
    public List<Carta_FernandaMolina_21668044> robar(int cantidad) {
        int n = Math.min(cantidad, cartas.size());
        List<Carta_FernandaMolina_21668044> robadas = new ArrayList<>(cartas.subList(0, n));
        cartas.subList(0, n).clear();
        return robadas; }


    /**
     * Devuelve un grupo de cartas al mazo. Se utiliza en {@link Juego_FernandaMolina_21668044} para prepararJugador
     * ya que la mano debe contar con 1 pokemon basico, y si no se cumple esta condicion, debe re-barajarse
     * @param devueltas lista de cartas que se van a devolver a la baraja
     */
    public void devolverCartas(List<Carta_FernandaMolina_21668044> devueltas) {
        cartas.addAll(devueltas);
    }

    /**
     * Busca un pokemon random en las cartas del mazo, lo saca y lo retorna para que pueda ser
     * utilizado en {@link EfectoPokeball_FernandaMolina_21668044}
     * @return pokemon seleccionado de manera random o null en caso de que no hayan pokemon diosponibles
     */
    public CartaPokemon_FernandaMolina_21668044 buscarPokemonRandom() {
        List<CartaPokemon_FernandaMolina_21668044> pokemones = new ArrayList<>();
        for (Carta_FernandaMolina_21668044 carta : cartas) {
            if (carta instanceof CartaPokemon_FernandaMolina_21668044) {
                pokemones.add((CartaPokemon_FernandaMolina_21668044) carta);}}

        if (pokemones.isEmpty()) {return null;}

        Random random = new Random();
        CartaPokemon_FernandaMolina_21668044 elegido = pokemones.get(random.nextInt(pokemones.size()));
        cartas.remove(elegido);
        return elegido;
    }
}


