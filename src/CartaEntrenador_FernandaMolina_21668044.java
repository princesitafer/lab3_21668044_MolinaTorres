public class CartaEntrenador_FernandaMolina_21668044 extends Carta_FernandaMolina_21668044 {

    private final String tipo;
    private final String texto;
    private final Efecto_FernandaMolina_21668044 efecto;

    //constructor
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
