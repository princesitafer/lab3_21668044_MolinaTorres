import java.util.ArrayList;
import java.util.List;

public class Mazo_FernandaMolina_21668044 {
    private static int contadorId = 0;
    private final int id;
    private final List<Carta_FernandaMolina_21668044> cartas;

    private Mazo_FernandaMolina_21668044(List<Carta_FernandaMolina_21668044> cartas) {
        this.id = contadorId++;
        this.cartas = cartas;
    }

    public static Mazo_FernandaMolina_21668044 crear(List<Carta_FernandaMolina_21668044> cartas) {
        if (!esValido(cartas)) {
            return null;
        }
        return new Mazo_FernandaMolina_21668044(new ArrayList<>(cartas));
    }

    //Falta hacer el metodo es validodonde verifica el mazo!!
    }

