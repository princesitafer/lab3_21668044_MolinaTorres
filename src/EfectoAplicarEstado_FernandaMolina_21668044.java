import java.util.List;

/**
 * Clase la cual aplica un efecto de los siguientes {@link EstadoPokemon_FernandaMolina_21668044} al pokemon rival.
 * Se utiliza para habilidades
 */
public class EfectoAplicarEstado_FernandaMolina_21668044 implements Efecto_FernandaMolina_21668044{
    private final EstadoPokemon_FernandaMolina_21668044 estado;

    /**
     * Crea un efecto que aplica el estado dado al pokemon objetivo
     * @param estado estado a aplicar
     */
    public EfectoAplicarEstado_FernandaMolina_21668044(EstadoPokemon_FernandaMolina_21668044 estado) {
            this.estado = estado;}

        @Override
        public Juego_FernandaMolina_21668044 ejecutar(Juego_FernandaMolina_21668044 juegoIn, List<Object> argsExtras) {
            if (argsExtras == null || argsExtras.isEmpty()) {
                System.out.println("Esta habilidad necesita un pokemon objetivo");
                return juegoIn;}

            Object primerArg = argsExtras.get(0);
            if (!(primerArg instanceof CartaEnJuego_FernandaMolina_21668044)) {
                System.out.println("No se le puede aplicar la habilidad a esa carta...");
                return juegoIn;}

            CartaEnJuego_FernandaMolina_21668044 objetivo = (CartaEnJuego_FernandaMolina_21668044) primerArg;
            objetivo.cambiarEstado(estado);
            System.out.println(objetivo.getCarta().getNombre() + " ahora esta " + estado);
            return juegoIn;}
}
