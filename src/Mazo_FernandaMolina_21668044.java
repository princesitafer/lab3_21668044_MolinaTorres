import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Mazo_FernandaMolina_21668044 {
    private static int contadorId = 0;
    private final int id;
    private final List<Carta_FernandaMolina_21668044> cartas;

    //constructor
    private Mazo_FernandaMolina_21668044(List<Carta_FernandaMolina_21668044> cartas) {
        this.id = contadorId++;
        this.cartas = cartas;
    }

    //metodos
    public static Mazo_FernandaMolina_21668044 crear(List<Carta_FernandaMolina_21668044> cartas) {
        if (!esValido(cartas)) {
            return null; }
        return new Mazo_FernandaMolina_21668044(new ArrayList<>(cartas));
    }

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

    public List<Carta_FernandaMolina_21668044> robar(int cantidad) {
        int n = Math.min(cantidad, cartas.size());
        List<Carta_FernandaMolina_21668044> robadas = new ArrayList<>(cartas.subList(0, n));
        cartas.subList(0, n).clear();
        return robadas; }

    public void devolverCartas(List<Carta_FernandaMolina_21668044> devueltas) {
        cartas.addAll(devueltas);
    }
}


