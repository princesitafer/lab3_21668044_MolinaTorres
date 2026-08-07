import java.util.List;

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

        //constructor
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


        //pertenencia para hacer posible la evolucion y/o creacion de mazo
        public boolean esBasico() {
            return evolucionaDe == null;
        }
    }