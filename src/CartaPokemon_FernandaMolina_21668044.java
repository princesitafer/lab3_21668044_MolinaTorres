import java.util.List;

/**
 * Representa una carta pokemon propia del "catalogo", tiene atribujos fijos como vida,
 * evolucion, debilidad, resistencia, costoRetirada, si es EX, habilidad y ataques.
 * Esta carta no cambia sus atributos por lo cual no contiene un estado a diferencia
 * de {@link CartaEnJuego_FernandaMolina_21668044}
 */
    public class CartaPokemon_FernandaMolina_21668044 extends Carta_FernandaMolina_21668044 {
        private final String evolucionaDe;
        private final int ps;
        private final String tipo;
        private final String debilidad;
        private final String resistencia;
        private final int costoRetirada;
        private final boolean esEX;
        private final Ataque_FernandaMolina_21668044 habilidad;
        private final List<Ataque_FernandaMolina_21668044> ataques;

    /**
     * Constructor, crea una nueva carta pokemon
     * @param expansion coleccion a la que pertenece
     * @param numero numeracion de la carta dentro de su expansion
     * @param nombre nombre del pokemon
     * @param evolucionaDe nombre del pokemon del que evoluciona (opcional)
     * @param ps puntos de vida base de un pokemon
     * @param tipo tipo de energia del pokemon (fuego, hada, agua, ...)
     * @param debilidad tipo de energia a la cual es pokemon en debil (recibe el doble de dano)
     * @param resistencia tipo de energia el cual el pokemon resiste (mitiga 30puntos de dano)
     * @param costoRetirada cantidad de energia que cuesta retirar este pokemon del campo activo
     * @param esEX true en caso de que la carta del pokemon sea EX
     * @param habilidad la habilidad del pokemon (opcional)
     * @param ataques lista de ataques del pokemon (max 3)
     */
        public CartaPokemon_FernandaMolina_21668044(String expansion, int numero, String nombre, String evolucionaDe, int ps, String tipo, String debilidad, String resistencia,
                                                  int costoRetirada, boolean esEX, Ataque_FernandaMolina_21668044 habilidad, List<Ataque_FernandaMolina_21668044> ataques) {
            super(expansion, numero, nombre);
            this.evolucionaDe = evolucionaDe;
            this.ps = ps;
            this.tipo = tipo;
            this.debilidad = debilidad;
            this.resistencia = resistencia;
            this.costoRetirada = costoRetirada;
            this.esEX = esEX;
            this.habilidad = habilidad;
            this.ataques = ataques;
        }

        //gettes
        public String getEvolucionaDe() {
            return evolucionaDe;
        }

        public int getPs() {
            return ps;
        }

        public String getTipo() {
            return tipo;
        }

        public String getDebilidad() {
            return debilidad;
        }

        public String getResistencia() {
            return resistencia;
        }

        public int getCostoRetirada() {
            return costoRetirada;
        }

        public boolean esEX() {
            return esEX;
        }

        public Ataque_FernandaMolina_21668044 getHabilidad() { return habilidad;}

        public List<Ataque_FernandaMolina_21668044> getAtaques() { return ataques;}

    /**
     * Pertenencia, indica si el pokemon es basico. O sea no tiene una pre-evolucion.
     * Se utiliza para ver si un mazo es valido (debe contener almenos 1 pokemon basico) y
     * en caso de querer jugar un pokemon a banca, debe ser basico
     * @return true si el pokemon es basico (no evoluciona de otro)
     */
        public boolean esBasico() {
            return evolucionaDe == null;
        }
    }