/**
 * Representa una carta tipo entrenador, esta tiene 2 tipos posibles (partidario y objeto)
 * Contiene un tipo, texto y el efecto que aplica al utilizarla
 */
public class CartaEntrenador_FernandaMolina_21668044 extends Carta_FernandaMolina_21668044 {

    private final String tipo;
    private final String texto;
    private final Efecto_FernandaMolina_21668044 efecto;

    /**
     * Constructor, crea una nueva carta entrenador
     * @param expansion coleccion a la que pertenece la carta
     * @param numero numeracion de la carta dentro de su coleccion
     * @param nombre nombre de la carta
     * @param tipo el tipo de la carta (partidario u objeto)
     * @param texto descripcion o regla de la carta (opcional)
     * @param efecto efecto que aplica al jugarse esta
     */
    public CartaEntrenador_FernandaMolina_21668044(String expansion, int numero, String nombre, String tipo, String texto, Efecto_FernandaMolina_21668044 efecto) {
            super(expansion, numero, nombre);
            this.tipo = tipo;
            this.texto = texto;
            this.efecto = efecto;
        }

        //getters
        public String getTipo() {
            return tipo;
        }

        public String getTexto() {
            return texto;
        }

        public Efecto_FernandaMolina_21668044 getEfecto() {
            return efecto;
        }
    }
